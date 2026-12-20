package com.nyklundamade.pickulacka;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.EditText;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.regex.Pattern;

/**
 * Společné pomocné metody pro čtení a zobrazování čísel ve všech převodnících.
 */
public final class Cisla {

    private static final Pattern POVOLENY_VSTUP = Pattern.compile("[0-9]*[.,]?[0-9]*");

    private Cisla() {
    }

    /**
     * Filtr, který do pole pustí jen nezáporné desetinné číslo. Jako oddělovač
     * bere tečku i čárku (některé klávesnice nabízejí jen čárku).
     */
    public static InputFilter desetinnyFiltr() {
        return (CharSequence source, int start, int end, Spanned dest, int dstart, int dend) -> {
            StringBuilder builder = new StringBuilder(dest);
            builder.replace(dstart, dend, source.subSequence(start, end).toString());
            return POVOLENY_VSTUP.matcher(builder).matches() ? null : "";
        };
    }

    /**
     * Když je v poli jen nula (např. "0.0"), vymaže ho, ať se dá rovnou psát.
     */
    public static void vymazNulu(EditText pole) {
        if (parsuj(pole.getText()) == 0.0 && pole.length() > 0) {
            pole.setText("");
        }
    }

    /**
     * Bezpečně převede text z pole na číslo. Prázdný text, samotná tečka/čárka
     * nebo cokoliv nečitelného vrátí 0 místo pádu aplikace.
     */
    public static double parsuj(CharSequence text) {
        if (text == null) {
            return 0.0;
        }
        String s = text.toString().trim().replace(',', '.');
        if (s.isEmpty() || s.equals(".")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    /**
     * Naformátuje číslo pro zobrazení: max. 6 desetinných míst, bez vědecké
     * notace (např. "1.0E7"), kterou by pak nešlo v poli upravovat.
     * Hodnoty menší než 0,001 se zobrazí jako "0.0".
     */
    public static String formatuj(double hodnota) {
        if (Double.isNaN(hodnota) || Double.isInfinite(hodnota) || hodnota < 0.001) {
            return "0.0";
        }
        String text = BigDecimal.valueOf(hodnota)
                .setScale(6, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString();
        return text.contains(".") ? text : text + ".0";
    }
}
