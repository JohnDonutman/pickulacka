package com.nyklundamade.pickulacka.fragmenty;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.nyklundamade.pickulacka.Cisla;
import com.nyklundamade.pickulacka.R;
import com.nyklundamade.pickulacka.enumTridy.CasEnum;

public class CasFragment extends Fragment {

    // Kolik minut trvá jedna jednotka (pořadí odpovídá polím níže)
    private static final double MINUT_DNESEK = 1440;
    private static final double MINUT_POZDEJC = 941.22;
    private static final double MINUT_PIVKO = 38.756;
    private static final double MINUT_UZJDU = 15;
    private static final double MINUT_MNULT = 2.34;

    private Spinner jednotkySpinner;
    private TextView zpozdeniZnackaTextView;
    private EditText casEditText, zpozdeniEditText, dneskEditText, pozdejcEditText, pivkoEditText, uzjduEditText, mnultEditText;
    private EditText[] vsechnaPole;

    /** Kolik minut má aktuálně zvolená jednotka. */
    private double koeficientZnacky = 1.0;
    /** Čas zadaný v poli "Čas" (ve zvolené jednotce). */
    private double casZadany = 0.0;
    /** Zpoždění (ve zvolené jednotce), přičítá se k zadanému času. */
    private double zpozdeni = 0.0;

    private final TextWatcher textWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        @Override
        public void afterTextChanged(Editable s) {
            double hodnota = Cisla.parsuj(s);
            if (casEditText.isFocused()) {
                casZadany = hodnota;
                prepocitej(casEditText);
            } else if (zpozdeniEditText.isFocused()) {
                zpozdeni = hodnota;
                prepocitej(zpozdeniEditText);
            } else if (dneskEditText.isFocused()) {
                nastavZOdvozene(hodnota * MINUT_DNESEK, dneskEditText);
            } else if (pozdejcEditText.isFocused()) {
                nastavZOdvozene(hodnota * MINUT_POZDEJC, pozdejcEditText);
            } else if (pivkoEditText.isFocused()) {
                nastavZOdvozene(hodnota * MINUT_PIVKO, pivkoEditText);
            } else if (uzjduEditText.isFocused()) {
                nastavZOdvozene(hodnota * MINUT_UZJDU, uzjduEditText);
            } else if (mnultEditText.isFocused()) {
                nastavZOdvozene(hodnota * MINUT_MNULT, mnultEditText);
            }
        }
    };

    private final View.OnFocusChangeListener onFocusChangeListener = (v, hasFocus) -> {
        if (hasFocus) {
            odeberListenery();
            Cisla.vymazNulu((EditText) v);
            ((EditText) v).addTextChangedListener(textWatcher);
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cas, container, false);

        casEditText = view.findViewById(R.id.editTextCas);
        zpozdeniEditText = view.findViewById(R.id.editTextZpozdeni);
        dneskEditText = view.findViewById(R.id.editTextDnesk);
        pozdejcEditText = view.findViewById(R.id.editTextPozdejc);
        pivkoEditText = view.findViewById(R.id.editTextPivko);
        uzjduEditText = view.findViewById(R.id.editTextUzjdu);
        mnultEditText = view.findViewById(R.id.editTextMnult);
        zpozdeniZnackaTextView = view.findViewById(R.id.textViewZpozdeniZnacka);

        vsechnaPole = new EditText[]{casEditText, zpozdeniEditText, dneskEditText, pozdejcEditText,
                pivkoEditText, uzjduEditText, mnultEditText};

        InputFilter[] filtry = new InputFilter[]{Cisla.desetinnyFiltr()};
        for (EditText pole : vsechnaPole) {
            pole.setFilters(filtry);
            pole.setOnFocusChangeListener(onFocusChangeListener);
        }

        jednotkySpinner = view.findViewById(R.id.spinnerJendotkyCas);

        String[] znacky = new String[CasEnum.values().length];
        for (int i = 0; i < CasEnum.values().length; i++) {
            znacky[i] = CasEnum.values()[i].getZnacka();
        }

        ArrayAdapter<String> znackyAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, znacky);
        znackyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        jednotkySpinner.setAdapter(znackyAdapter);
        jednotkySpinner.setSelection(CasEnum.MINUTA.ordinal());

        jednotkySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                CasEnum znacka = CasEnum.values()[position];
                koeficientZnacky = minutVJednotce(znacka);
                zpozdeniZnackaTextView.setText(znacka.getZnacka());

                // Čísla v polích "Čas" a "Zpoždění" zůstanou, jen se berou v nové jednotce
                odeberListenery();
                prepocitej(null);
                vratListenerNaAktivniPole();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        return view;
    }

    private static double minutVJednotce(CasEnum znacka) {
        switch (znacka) {
            case SEKUNDA:
                return 1.0 / 60;
            case HODINA:
                return 60;
            case DEN:
                return 60 * 24;
            case MESIC:
                return 60 * 24 * 30;
            case ROK:
                return 60 * 24 * 365.25;
            case MINUTA:
            default:
                return 1.0;
        }
    }

    /**
     * Uživatel zadal některou odvozenou jednotku: celkový čas (vč. zpoždění) je daný,
     * do pole "Čas" se dopočítá čas bez zpoždění.
     */
    private void nastavZOdvozene(double celkemMinut, EditText zdroj) {
        casZadany = Math.max(0.0, celkemMinut / koeficientZnacky - zpozdeni);
        casEditText.setText(Cisla.formatuj(casZadany));
        zobrazOdvozene(celkemMinut, zdroj);
    }

    /** Přepočítá odvozené jednotky z času a zpoždění. */
    private void prepocitej(@Nullable EditText zdroj) {
        double celkemMinut = (casZadany + zpozdeni) * koeficientZnacky;
        zobrazOdvozene(celkemMinut, zdroj);
    }

    private void zobrazOdvozene(double celkemMinut, @Nullable EditText zdroj) {
        nastavPole(dneskEditText, celkemMinut / MINUT_DNESEK, zdroj);
        nastavPole(pozdejcEditText, celkemMinut / MINUT_POZDEJC, zdroj);
        nastavPole(pivkoEditText, celkemMinut / MINUT_PIVKO, zdroj);
        nastavPole(uzjduEditText, celkemMinut / MINUT_UZJDU, zdroj);
        nastavPole(mnultEditText, celkemMinut / MINUT_MNULT, zdroj);
    }

    private static void nastavPole(EditText pole, double hodnota, @Nullable EditText zdroj) {
        if (pole != zdroj) {
            pole.setText(Cisla.formatuj(hodnota));
        }
    }

    private void odeberListenery() {
        for (EditText pole : vsechnaPole) {
            pole.removeTextChangedListener(textWatcher);
        }
    }

    private void vratListenerNaAktivniPole() {
        for (EditText pole : vsechnaPole) {
            if (pole.isFocused()) {
                pole.addTextChangedListener(textWatcher);
                return;
            }
        }
    }
}
