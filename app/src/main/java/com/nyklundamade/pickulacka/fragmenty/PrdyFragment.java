package com.nyklundamade.pickulacka.fragmenty;

import android.Manifest;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.nyklundamade.pickulacka.MeracHlasitosti;
import com.nyklundamade.pickulacka.R;

import java.io.File;
import java.io.IOException;

public class PrdyFragment extends Fragment implements MeracHlasitosti.Posluchac {

    private static final String LOG_TAG = "PrdyFragment";

    private final MeracHlasitosti merac = new MeracHlasitosti();
    private File souborNahravky;
    private MediaPlayer player = null;

    private SeekBar prduchSeekbar, prdZvukSeekbar;
    private Button prdNahrajButton, prehrajPrdButton;
    private TextView fyzikalniProjevyTextView, nazevPrduchTextView, intenzitaPrduTextView, nazevPrdZvukTextView, infoPrdTextView;

    private final ActivityResultLauncher<String> zadostOMikrofon = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            povoleno -> {
                if (povoleno) {
                    spustMereni();
                } else if (infoPrdTextView != null) {
                    infoPrdTextView.setText(R.string.prd_bez_mikrofonu);
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_prdy, container, false);

        fyzikalniProjevyTextView = view.findViewById(R.id.textViewPrduchProjevy);
        nazevPrduchTextView = view.findViewById(R.id.textViewPrduchNazev);
        intenzitaPrduTextView = view.findViewById(R.id.textViewPrdDecibely);
        nazevPrdZvukTextView = view.findViewById(R.id.textViewPrdZvukNazev);
        prdNahrajButton = view.findViewById(R.id.buttonPrdNahraj);
        infoPrdTextView = view.findViewById(R.id.textViewInfoPrd);
        prehrajPrdButton = view.findViewById(R.id.buttonPrehrajPrd);

        souborNahravky = new File(requireContext().getCacheDir(), "prdek.wav");
        prehrajPrdButton.setVisibility(souborNahravky.exists() ? View.VISIBLE : View.GONE);

        prdNahrajButton.setOnClickListener(v -> prepniMereni());
        prehrajPrdButton.setOnClickListener(v -> prehrajPrd());

        prduchSeekbar = view.findViewById(R.id.seekBarPrduchovoCislo);
        prduchSeekbar.setMin(-1);
        prduchSeekbar.setMax(16);
        prduchSeekbar.setOnSeekBarChangeListener(new JenZmena() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                zobrazPrducha(progress);
            }
        });

        prdZvukSeekbar = view.findViewById(R.id.seekBarPrdZvuk);
        prdZvukSeekbar.setMin(0);
        prdZvukSeekbar.setMax((int) MeracHlasitosti.MAX_DB);
        prdZvukSeekbar.setOnSeekBarChangeListener(new JenZmena() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                zobrazIntenzitu(progress);
            }
        });

        // Ať popisky nejsou prázdné, dokud uživatel nepohne posuvníkem
        zobrazPrducha(prduchSeekbar.getProgress());
        zobrazIntenzitu(prdZvukSeekbar.getProgress());

        return view;
    }

    private void zobrazPrducha(int stupen) {
        nazevPrduchTextView.setText(ukazPrduchovoCisloNazev(stupen));
        fyzikalniProjevyTextView.setText(ukazFyzikalniProjevyPrducha(stupen));
    }

    private void zobrazIntenzitu(int db) {
        intenzitaPrduTextView.setText(db > 125
                ? getString(R.string.prd_db_nad_max)
                : getString(R.string.prd_db, db));
        nazevPrdZvukTextView.setText(ukazNazevZvukuPrdu(db));
    }

    private String ukazFyzikalniProjevyPrducha(int stupen) {
        String prduchovoCislo = "";
        switch (stupen) {
            case -1: {
                prduchovoCislo = "Nelze nic cítit, smrad mizí v rektu";
                break;
            }
            case 0: {
                prduchovoCislo = "Nedetekovatelné";
                break;
            }
            case 1: {
                prduchovoCislo = "Smrdí bez následků";
                break;
            }
            case 2: {
                prduchovoCislo = "Chlupy na zadnici se pohybují (občas dochází k depilaci)";
                break;
            }
            case 3: {
                prduchovoCislo = "Proud rozvíří prach v okolí";
                break;
            }
            case 4: {
                prduchovoCislo = "Hmatem lze zachytit proud plynu";
                break;
            }
            case 5: {
                prduchovoCislo = "Papír se vznáší";
                break;
            }
            case 6: {
                prduchovoCislo = "Malé předměty padají";
                break;
            }
            case 7: {
                prduchovoCislo = "Předměty padají z poliček";
                break;
            }
            case 8: {
                prduchovoCislo = "Padá nábytek";
                break;
            }
            case 9: {
                prduchovoCislo = "Mění dřevo v dřevotřísku při přímém kontaktu";
                break;
            }
            case 10: {
                prduchovoCislo = "Zdi se boří";
                break;
            }
            case 11: {
                prduchovoCislo = "Domy padají";
                break;
            }
            case 12: {
                prduchovoCislo = "Odhazuje domy v okolí, prdel exploduje";
                break;
            }
            case 13: {
                prduchovoCislo = "Vznikají malé vulkány";
                break;
            }
            case 14: {
                prduchovoCislo = "Poruší zemskou kůru, může způsobit zemětřesení";
                break;
            }
            case 15: {
                prduchovoCislo = "Spustí obrovský jaderný výbuch";
                break;
            }
            case 16: {
                prduchovoCislo = "Konec světa (intenzita jako výbuch supernovy)";
                break;
            }
        }
        return prduchovoCislo;
    }

    private String ukazPrduchovoCisloNazev(int stupen) {
        String fyzikalniProjevy = "";
        switch (stupen) {
            case -1: {
                fyzikalniProjevy = "-1 - Smradocuc";
                break;
            }
            case 0: {
                fyzikalniProjevy = "0 - Úplné bezprdí";
                break;
            }
            case 1: {
                fyzikalniProjevy = "1 - Větříček";
                break;
            }
            case 2: {
                fyzikalniProjevy = "2 - Šeptoun/syčák";
                break;
            }
            case 3: {
                fyzikalniProjevy = "3 - Bubloun/kňoural";
                break;
            }
            case 4: {
                fyzikalniProjevy = "4 - Brumloun/kvičoun";
                break;
            }
            case 5: {
                fyzikalniProjevy = "5 - Praskoun/hvízdal";
                break;
            }
            case 6: {
                fyzikalniProjevy = "6 - Motorák";
                break;
            }
            case 7: {
                fyzikalniProjevy = "7 - Kokrhel/Ruprecht";
                break;
            }
            case 8: {
                fyzikalniProjevy = "8 - Decikrhel/Rarach";
                break;
            }
            case 9: {
                fyzikalniProjevy = "9 - Kilokrhel/Rachman";
                break;
            }
            case 10: {
                fyzikalniProjevy = "10 - Kontratrhel";
                break;
            }
            case 11: {
                fyzikalniProjevy = "11 - Kraken";
                break;
            }
            case 12: {
                fyzikalniProjevy = "12 - Utrhprdel";
                break;
            }
            case 13: {
                fyzikalniProjevy = "13 - Vybuchprdel";
                break;
            }
            case 14: {
                fyzikalniProjevy = "14 - Terrathel";
                break;
            }
            case 15: {
                fyzikalniProjevy = "15 - Světotrhel";
                break;
            }
            case 16: {
                fyzikalniProjevy = "16 - Armageddon";
                break;
            }
        }
        return fyzikalniProjevy;
    }

    private String ukazNazevZvukuPrdu(int intenzita) {
        String nazev = "";
        if (0 <= intenzita && intenzita < 10) {
            nazev = "Tichoun";
        }
        if (10 <= intenzita && intenzita < 30) {
            nazev = "Šeptíček";
        }
        if (30 <= intenzita && intenzita < 50) {
            nazev = "Šumiduch";
        }
        if (50 <= intenzita && intenzita < 60) {
            nazev = "Bublifuk";
        }
        if (60 <= intenzita && intenzita < 70) {
            nazev = "Břeněk";
        }
        if (70 <= intenzita && intenzita < 90) {
            nazev = "Řachan";
        }
        if (90 <= intenzita && intenzita < 120) {
            nazev = "Křachan";
        }
        if (120 <= intenzita && intenzita < 126) {
            nazev = "Hřmohrom";
        }
        if (126 <= intenzita) {
            nazev = "Sonický třesk";
        }
        return nazev;
    }

    // ---------- Měření hlasitosti mikrofonem ----------

    private void prepniMereni() {
        if (merac.bezi()) {
            merac.zastav();
            return;
        }
        // O mikrofon žádáme až ve chvíli, kdy chce uživatel opravdu měřit
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.RECORD_AUDIO)
                == PackageManager.PERMISSION_GRANTED) {
            spustMereni();
        } else {
            zadostOMikrofon.launch(Manifest.permission.RECORD_AUDIO);
        }
    }

    private void spustMereni() {
        uvolniPrehravac();
        if (!merac.spust(requireContext(), souborNahravky, this)) {
            infoPrdTextView.setText(R.string.prd_mikrofon_chyba);
            return;
        }
        prdZvukSeekbar.setProgress(0);
        prdZvukSeekbar.setEnabled(false);
        prdNahrajButton.setText(R.string.zastav_nahravani);
        prehrajPrdButton.setVisibility(View.GONE);
        infoPrdTextView.setText(getString(R.string.prd_merim, 0));
    }

    @Override
    public void naHladinu(double aktualniDb, double maxDb) {
        if (getView() == null) {
            return;
        }
        infoPrdTextView.setText(getString(R.string.prd_merim, (int) Math.round(aktualniDb)));
        prdZvukSeekbar.setProgress((int) Math.round(maxDb));
    }

    @Override
    public void naKonec(boolean nahravkaOk, double maxDb) {
        if (getView() == null) {
            return;
        }
        prdZvukSeekbar.setEnabled(true);
        prdZvukSeekbar.setProgress((int) Math.round(maxDb));
        prdNahrajButton.setText(R.string.prdnu_ted);
        prehrajPrdButton.setVisibility(nahravkaOk ? View.VISIBLE : View.GONE);
        infoPrdTextView.setText(nahravkaOk
                ? getString(R.string.prd_vysledek, (int) Math.round(maxDb))
                : getString(R.string.prd_mikrofon_chyba));
    }

    private void prehrajPrd() {
        if (!souborNahravky.exists() || merac.bezi()) {
            return;
        }
        uvolniPrehravac();
        player = new MediaPlayer();
        player.setOnCompletionListener(mp -> uvolniPrehravac());
        try {
            player.setDataSource(souborNahravky.getAbsolutePath());
            player.prepare();
            player.start();
            // Ať uživatel ví, že se přehrává – tlačítko zešedne, dokud přehrávání neskončí
            prehrajPrdButton.setEnabled(false);
            prehrajPrdButton.setText(R.string.prehravam_prd);
            prdNahrajButton.setEnabled(false);
        } catch (IOException | RuntimeException e) {
            Log.e(LOG_TAG, "Přehrání se nepodařilo", e);
            uvolniPrehravac();
        }
    }

    private void uvolniPrehravac() {
        if (player != null) {
            player.release();
            player = null;
        }
        if (prehrajPrdButton != null) {
            prehrajPrdButton.setEnabled(true);
            prehrajPrdButton.setText(R.string.prehraj_prd);
            prdNahrajButton.setEnabled(true);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        // Při přechodu na jinou stránku nebo z aplikace uvolníme mikrofon i přehrávač
        merac.zastav();
        uvolniPrehravac();
    }

    /** SeekBar listener, u kterého nás zajímá jen změna hodnoty. */
    private abstract static class JenZmena implements SeekBar.OnSeekBarChangeListener {
        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
