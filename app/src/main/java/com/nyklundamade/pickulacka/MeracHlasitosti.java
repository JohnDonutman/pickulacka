package com.nyklundamade.pickulacka;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/**
 * Měří hlasitost z mikrofonu a zároveň ukládá nahrávku do WAV souboru.
 * <p>
 * Používá {@link AudioRecord} se zdrojem bez automatického řízení zesílení (AGC),
 * jinak by telefon hlasité zvuky ztlumil a tiché zesílil a měření by nemělo smysl.
 * Hlasitost se počítá jako RMS v krátkých oknech (50 ms), ne z jednoho špičkového vzorku.
 * Výsledek je jen orientační – mikrofony v telefonech nejsou kalibrované.
 */
public class MeracHlasitosti {

    public interface Posluchac {
        /** Voláno na hlavním vlákně zhruba 20× za sekundu. */
        void naHladinu(double aktualniDb, double maxDb);

        /** Voláno na hlavním vlákně po skončení měření. */
        void naKonec(boolean nahravkaOk, double maxDb);
    }

    private static final String TAG = "MeracHlasitosti";

    static final int VZORKOVANI = 44100;
    /** Posun z dBFS (digitální úroveň) na přibližné dB SPL. Typicky 90–100 dB podle telefonu. */
    static final double KALIBRACE_DB = 90.0;
    public static final double MAX_DB = 130.0;
    private static final int OKNO_MS = 50;
    /** Začátek nahrávky ignorujeme – je v něm cvaknutí tlačítka a náběh mikrofonu. */
    private static final int IGNOROVAT_MS = 300;
    /** Měření se samo zastaví po této době. */
    public static final int MAX_DELKA_MS = 10_000;

    private final Handler hlavniVlakno = new Handler(Looper.getMainLooper());
    private volatile boolean bezi = false;
    private Thread vlakno;

    public boolean bezi() {
        return bezi;
    }

    /**
     * Spustí měření. Vrací false, pokud chybí oprávnění nebo mikrofon nejde otevřít.
     */
    public boolean spust(@NonNull Context context, @NonNull File soubor, @NonNull Posluchac posluchac) {
        if (bezi || (vlakno != null && vlakno.isAlive())) {
            return false; // předchozí měření ještě dobíhá
        }
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            return false;
        }

        int vzorkuVOkne = VZORKOVANI * OKNO_MS / 1000;
        int minBuffer = AudioRecord.getMinBufferSize(VZORKOVANI,
                AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT);
        if (minBuffer <= 0) {
            return false;
        }

        AudioRecord rekorder;
        try {
            rekorder = new AudioRecord(zdrojBezAgc(context), VZORKOVANI,
                    AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT,
                    Math.max(minBuffer, vzorkuVOkne * 2 * 4));
        } catch (IllegalArgumentException | SecurityException e) {
            Log.e(TAG, "AudioRecord nejde vytvořit", e);
            return false;
        }
        if (rekorder.getState() != AudioRecord.STATE_INITIALIZED) {
            rekorder.release();
            return false;
        }
        try {
            rekorder.startRecording();
        } catch (IllegalStateException e) {
            rekorder.release();
            return false;
        }

        bezi = true;
        vlakno = new Thread(() -> mer(rekorder, soubor, vzorkuVOkne, posluchac), "MeracHlasitosti");
        vlakno.start();
        return true;
    }

    /** Požádá o zastavení; {@link Posluchac#naKonec} přijde po uložení souboru. */
    public void zastav() {
        bezi = false;
    }

    private void mer(AudioRecord rekorder, File soubor, int vzorkuVOkne, Posluchac posluchac) {
        short[] okno = new short[vzorkuVOkne];
        byte[] bajty = new byte[vzorkuVOkne * 2];
        int maxOken = MAX_DELKA_MS / OKNO_MS;
        int ignorovatOken = IGNOROVAT_MS / OKNO_MS;
        long zapsanoBajtu = 0;
        double maxDb = 0;
        boolean ok = true;

        try (OutputStream out = new BufferedOutputStream(new FileOutputStream(soubor))) {
            out.write(new byte[44]); // místo pro WAV hlavičku, doplní se na konci

            for (int i = 0; bezi && i < maxOken; i++) {
                int precteno = 0;
                while (precteno < vzorkuVOkne && bezi) {
                    int n = rekorder.read(okno, precteno, vzorkuVOkne - precteno);
                    if (n < 0) {
                        throw new IOException("AudioRecord.read vrátil chybu " + n);
                    }
                    precteno += n;
                }
                if (precteno == 0) {
                    break;
                }

                for (int j = 0; j < precteno; j++) {
                    bajty[2 * j] = (byte) (okno[j] & 0xff);
                    bajty[2 * j + 1] = (byte) ((okno[j] >> 8) & 0xff);
                }
                out.write(bajty, 0, precteno * 2);
                zapsanoBajtu += precteno * 2L;

                if (i < ignorovatOken) {
                    continue;
                }
                double db = naDecibely(rms(okno, precteno));
                if (db > maxDb) {
                    maxDb = db;
                }
                final double aktualni = db;
                final double max = maxDb;
                hlavniVlakno.post(() -> posluchac.naHladinu(aktualni, max));
            }
        } catch (IOException | RuntimeException e) {
            Log.e(TAG, "Chyba při nahrávání", e);
            ok = false;
        } finally {
            try {
                rekorder.stop();
            } catch (IllegalStateException ignored) {
                // už zastaveno
            }
            rekorder.release();
        }

        if (ok) {
            try {
                zapisWavHlavicku(soubor, zapsanoBajtu);
            } catch (IOException e) {
                Log.e(TAG, "Nejde zapsat WAV hlavičku", e);
                ok = false;
            }
        }

        bezi = false;
        final boolean vysledek = ok && zapsanoBajtu > 0;
        final double max = maxDb;
        hlavniVlakno.post(() -> posluchac.naKonec(vysledek, max));
    }

    private static int zdrojBezAgc(Context context) {
        AudioManager am = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
        if (am != null && "true".equals(am.getProperty(AudioManager.PROPERTY_SUPPORT_AUDIO_SOURCE_UNPROCESSED))) {
            return MediaRecorder.AudioSource.UNPROCESSED;
        }
        // VOICE_RECOGNITION má podle požadavků Androidu vypnuté AGC i potlačení šumu
        return MediaRecorder.AudioSource.VOICE_RECOGNITION;
    }

    static double rms(short[] vzorky, int pocet) {
        if (pocet <= 0) {
            return 0;
        }
        double soucet = 0;
        for (int i = 0; i < pocet; i++) {
            soucet += (double) vzorky[i] * vzorky[i];
        }
        return Math.sqrt(soucet / pocet);
    }

    /** Převede RMS 16bitových vzorků na přibližné dB SPL v rozsahu 0–130. */
    static double naDecibely(double rms) {
        if (rms <= 0) {
            return 0;
        }
        double dbfs = 20 * Math.log10(rms / 32768.0);
        double db = dbfs + KALIBRACE_DB;
        return Math.max(0, Math.min(MAX_DB, db));
    }

    private static void zapisWavHlavicku(File soubor, long delkaDat) throws IOException {
        int kanaly = 1;
        int bitu = 16;
        int bajtuZaSekundu = VZORKOVANI * kanaly * bitu / 8;
        try (RandomAccessFile f = new RandomAccessFile(soubor, "rw")) {
            f.seek(0);
            f.writeBytes("RIFF");
            f.writeInt(Integer.reverseBytes((int) (36 + delkaDat)));
            f.writeBytes("WAVE");
            f.writeBytes("fmt ");
            f.writeInt(Integer.reverseBytes(16));
            f.writeShort(Short.reverseBytes((short) 1)); // PCM
            f.writeShort(Short.reverseBytes((short) kanaly));
            f.writeInt(Integer.reverseBytes(VZORKOVANI));
            f.writeInt(Integer.reverseBytes(bajtuZaSekundu));
            f.writeShort(Short.reverseBytes((short) (kanaly * bitu / 8)));
            f.writeShort(Short.reverseBytes((short) bitu));
            f.writeBytes("data");
            f.writeInt(Integer.reverseBytes((int) delkaDat));
        }
    }
}
