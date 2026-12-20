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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.nyklundamade.pickulacka.Cisla;
import com.nyklundamade.pickulacka.R;
import com.nyklundamade.pickulacka.enumTridy.VzdalenostEnum;
import org.jetbrains.annotations.NotNull;

public class VzdalenostFragment extends Fragment {

    private Spinner jednotkySpinner;
    private EditText palceEditText, penisyEditText, schodyEditText,
            sloniEditText, fabieEditText, danEditText, stadionyEditText,
            glompyEditText, zemekouleEditText, geldolfyEditText, vzdalenostEditText,
            bazenyEditText, vaclavakyEditText;
    private double koeficientZnacky, palceAktualni, penisyAktualni,
            schodyAktualni, sloniAktualni, fabieAktualni, danAktualni,
            stadionyAktualni, glompyAktualni, zemekouleAktualni, geldolfyAktualni,
            vzdalenostAktualni, bazenyAktualni, vaclavakyAktualni;
    private VzdalenostEnum aktualniZnacka;
    private final TextWatcher textWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {

        }

        @Override
        public void afterTextChanged(Editable s) {
            if (palceEditText.isFocused()) {
                pocitejPalce(s);
            } else if (penisyEditText.isFocused()) {
                pocitejPenisy(s);
            } else if (schodyEditText.isFocused()) {
                pocitejSchody(s);
            } else if (sloniEditText.isFocused()) {
                pocitejSlony(s);
            } else if (fabieEditText.isFocused()) {
                pocitejFabie(s);
            } else if (danEditText.isFocused()) {
                pocitejDan(s);
            } else if (stadionyEditText.isFocused()) {
                pocitejStadiony(s);
            } else if (glompyEditText.isFocused()) {
                pocitejGlompy(s);
            } else if (zemekouleEditText.isFocused()) {
                pocitejZemekoule(s);
            } else if (geldolfyEditText.isFocused()) {
                pocitejGeldolfy(s);
            } else if (vzdalenostEditText.isFocused()) {
                pocitejVzdalenost(s);
            } else if (bazenyEditText.isFocused()) {
                pocitejBazeny(s);
            } else if (vaclavakyEditText.isFocused()) {
                pocitejVaclavaky(s);
            }

        }
    };

    private final View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() {
        @Override
        public void onFocusChange(View v, boolean hasFocus) {
            if (hasFocus) {
                EditText editText = (EditText) v;

                palceEditText.removeTextChangedListener(textWatcher);
                penisyEditText.removeTextChangedListener(textWatcher);
                schodyEditText.removeTextChangedListener(textWatcher);
                sloniEditText.removeTextChangedListener(textWatcher);
                fabieEditText.removeTextChangedListener(textWatcher);
                danEditText.removeTextChangedListener(textWatcher);
                stadionyEditText.removeTextChangedListener(textWatcher);
                glompyEditText.removeTextChangedListener(textWatcher);
                zemekouleEditText.removeTextChangedListener(textWatcher);
                geldolfyEditText.removeTextChangedListener(textWatcher);
                vzdalenostEditText.removeTextChangedListener(textWatcher);
                bazenyEditText.removeTextChangedListener(textWatcher);
                vaclavakyEditText.removeTextChangedListener(textWatcher);

                Cisla.vymazNulu(editText);

                editText.addTextChangedListener(textWatcher);
            }
        }
    };

    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_vzdalenost, container, false);

        koeficientZnacky = 1.0;

        palceAktualni = 0.0;
        penisyAktualni = 0.0;
        schodyAktualni = 0.0;
        sloniAktualni = 0.0;
        fabieAktualni = 0.0;
        danAktualni = 0.0;
        stadionyAktualni = 0.0;
        glompyAktualni = 0.0;
        zemekouleAktualni = 0.0;
        geldolfyAktualni = 0.0;
        vzdalenostAktualni = 0.0;
        bazenyAktualni = 0.0;
        vaclavakyAktualni = 0.0;

        InputFilter decimalFilter = Cisla.desetinnyFiltr();

        vzdalenostEditText = view.findViewById(R.id.editTextVzdalenost);
        palceEditText = view.findViewById(R.id.editTextPalce);
        penisyEditText = view.findViewById(R.id.editTextPenisy);
        schodyEditText = view.findViewById(R.id.editTextSchody);
        sloniEditText = view.findViewById(R.id.editTextSloni);
        fabieEditText = view.findViewById(R.id.editTextFabie);
        danEditText = view.findViewById(R.id.editTextDan);
        stadionyEditText = view.findViewById(R.id.editTextStadiony);
        glompyEditText = view.findViewById(R.id.editTextGlompy);
        zemekouleEditText = view.findViewById(R.id.editTextZemekoule);
        geldolfyEditText = view.findViewById(R.id.editTextGeldolfy);
        bazenyEditText = view.findViewById(R.id.editTextBazeny);
        vaclavakyEditText = view.findViewById(R.id.editTextVaclavaky);

        vzdalenostEditText.setFilters(new InputFilter[]{decimalFilter});
        palceEditText.setFilters(new InputFilter[]{decimalFilter});
        penisyEditText.setFilters(new InputFilter[]{decimalFilter});
        schodyEditText.setFilters(new InputFilter[]{decimalFilter});
        sloniEditText.setFilters(new InputFilter[]{decimalFilter});
        fabieEditText.setFilters(new InputFilter[]{decimalFilter});
        danEditText.setFilters(new InputFilter[]{decimalFilter});
        stadionyEditText.setFilters(new InputFilter[]{decimalFilter});
        glompyEditText.setFilters(new InputFilter[]{decimalFilter});
        zemekouleEditText.setFilters(new InputFilter[]{decimalFilter});
        geldolfyEditText.setFilters(new InputFilter[]{decimalFilter});
        bazenyEditText.setFilters(new InputFilter[]{decimalFilter});
        vaclavakyEditText.setFilters(new InputFilter[]{decimalFilter});

        vzdalenostEditText.setOnFocusChangeListener(onFocusChangeListener);
        palceEditText.setOnFocusChangeListener(onFocusChangeListener);
        penisyEditText.setOnFocusChangeListener(onFocusChangeListener);
        schodyEditText.setOnFocusChangeListener(onFocusChangeListener);
        sloniEditText.setOnFocusChangeListener(onFocusChangeListener);
        fabieEditText.setOnFocusChangeListener(onFocusChangeListener);
        danEditText.setOnFocusChangeListener(onFocusChangeListener);
        stadionyEditText.setOnFocusChangeListener(onFocusChangeListener);
        glompyEditText.setOnFocusChangeListener(onFocusChangeListener);
        zemekouleEditText.setOnFocusChangeListener(onFocusChangeListener);
        geldolfyEditText.setOnFocusChangeListener(onFocusChangeListener);
        bazenyEditText.setOnFocusChangeListener(onFocusChangeListener);
        vaclavakyEditText.setOnFocusChangeListener(onFocusChangeListener);

        jednotkySpinner = view.findViewById(R.id.spinnerJendotkyVzdalenost);

        String[] znacky = new String[VzdalenostEnum.values().length];
        for (int i = 0; i < VzdalenostEnum.values().length; i++) {
            znacky[i] = VzdalenostEnum.values()[i].getZnacka();
        }

        ArrayAdapter<String> znackyAdapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_item, znacky);
        znackyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        jednotkySpinner.setAdapter(znackyAdapter);
        jednotkySpinner.setSelection(3);

        aktualniZnacka = VzdalenostEnum.fromString((String) jednotkySpinner.getSelectedItem());

        jednotkySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                vzdalenostEditText.removeTextChangedListener(textWatcher);
                palceEditText.removeTextChangedListener(textWatcher);
                penisyEditText.removeTextChangedListener(textWatcher);
                schodyEditText.removeTextChangedListener(textWatcher);
                sloniEditText.removeTextChangedListener(textWatcher);
                fabieEditText.removeTextChangedListener(textWatcher);
                danEditText.removeTextChangedListener(textWatcher);
                stadionyEditText.removeTextChangedListener(textWatcher);
                glompyEditText.removeTextChangedListener(textWatcher);
                zemekouleEditText.removeTextChangedListener(textWatcher);
                geldolfyEditText.removeTextChangedListener(textWatcher);
                bazenyEditText.removeTextChangedListener(textWatcher);
                vaclavakyEditText.removeTextChangedListener(textWatcher);

                double nasobitel = getNasobitel();

                // nastavím nový koeficient podle nově zvolené značky
                switch (position) {
                    case 0: {
                        koeficientZnacky = 0.001;
                        break;
                    }
                    case 1: {
                        koeficientZnacky = 0.01;
                        break;
                    }
                    case 2: {
                        koeficientZnacky = 0.1;
                        break;
                    }
                    case 3: {
                        koeficientZnacky = 1.0;
                        break;
                    }
                    case 4: {
                        koeficientZnacky = 1000.0;
                        break;
                    }
                }

                // následně spočítám skutečnou hodnotu
                palceAktualni = palceAktualni * nasobitel * koeficientZnacky;
                penisyAktualni = penisyAktualni * nasobitel * koeficientZnacky;
                schodyAktualni = schodyAktualni * nasobitel * koeficientZnacky;
                sloniAktualni = sloniAktualni * nasobitel * koeficientZnacky;
                fabieAktualni = fabieAktualni * nasobitel * koeficientZnacky;
                danAktualni = danAktualni * nasobitel * koeficientZnacky;
                stadionyAktualni = stadionyAktualni * nasobitel * koeficientZnacky;
                glompyAktualni = glompyAktualni * nasobitel * koeficientZnacky;
                zemekouleAktualni = zemekouleAktualni * nasobitel * koeficientZnacky;
                geldolfyAktualni = geldolfyAktualni * nasobitel * koeficientZnacky;
                bazenyAktualni = bazenyAktualni * nasobitel * koeficientZnacky;
                vaclavakyAktualni = vaclavakyAktualni * nasobitel * koeficientZnacky;

                // a nastavím jako text do polí
                palceEditText.setText(Cisla.formatuj(palceAktualni));
                penisyEditText.setText(Cisla.formatuj(penisyAktualni));
                schodyEditText.setText(Cisla.formatuj(schodyAktualni));
                sloniEditText.setText(Cisla.formatuj(sloniAktualni));
                fabieEditText.setText(Cisla.formatuj(fabieAktualni));
                danEditText.setText(Cisla.formatuj(danAktualni));
                stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
                glompyEditText.setText(Cisla.formatuj(glompyAktualni));
                zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
                geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
                bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
                vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));

                // nastavím novou aktuální značku
                aktualniZnacka = VzdalenostEnum.fromString((String) jednotkySpinner.getSelectedItem());

                // nastavím listenera na editText zpět
                if (vzdalenostEditText.isFocused()) {
                    vzdalenostEditText.addTextChangedListener(textWatcher);
                } else if (palceEditText.isFocused()) {
                    palceEditText.addTextChangedListener(textWatcher);
                } else if (penisyEditText.isFocused()) {
                    penisyEditText.addTextChangedListener(textWatcher);
                } else if (schodyEditText.isFocused()) {
                    schodyEditText.addTextChangedListener(textWatcher);
                } else if (sloniEditText.isFocused()) {
                    sloniEditText.addTextChangedListener(textWatcher);
                } else if (fabieEditText.isFocused()) {
                    fabieEditText.addTextChangedListener(textWatcher);
                } else if (danEditText.isFocused()) {
                    danEditText.addTextChangedListener(textWatcher);
                } else if (stadionyEditText.isFocused()) {
                    stadionyEditText.addTextChangedListener(textWatcher);
                } else if (glompyEditText.isFocused()) {
                    glompyEditText.addTextChangedListener(textWatcher);
                } else if (zemekouleEditText.isFocused()) {
                    zemekouleEditText.addTextChangedListener(textWatcher);
                } else if (geldolfyEditText.isFocused()) {
                    geldolfyEditText.addTextChangedListener(textWatcher);
                } else if (bazenyEditText.isFocused()) {
                    bazenyEditText.addTextChangedListener(textWatcher);
                } else if (vaclavakyEditText.isFocused()) {
                    vaclavakyEditText.addTextChangedListener(textWatcher);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        return view;
    }

    private double getNasobitel() {
        double nasobitel = 1.0;

        // zavedu násobitele pro převod na litry podle poslední volené značky
        if (aktualniZnacka.equals(VzdalenostEnum.MILIMETR)) {
            nasobitel = 1000;
        } else if (aktualniZnacka.equals(VzdalenostEnum.CENTIMETR)) {
            nasobitel = 100;
        } else if (aktualniZnacka.equals(VzdalenostEnum.DECIMETR)) {
            nasobitel = 10;
        } else if (aktualniZnacka.equals(VzdalenostEnum.KILOMETR)) {
            nasobitel = 0.001;
        }
        return nasobitel;
    }

    private void pocitejVzdalenost(Editable objemEditable) {
        vzdalenostAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle metrů
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejPalce(Editable objemEditable) {
        palceAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle metrů
        vzdalenostAktualni = palceAktualni * 0.0254 / koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejPenisy(Editable objemEditable) {
        penisyAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle metrů
        vzdalenostAktualni = penisyAktualni * 0.1312 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejSchody(Editable objemEditable) {
        schodyAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle metrů
        vzdalenostAktualni = schodyAktualni * 0.160036 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejSlony(Editable objemEditable) {
        sloniAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle metrů
        vzdalenostAktualni = sloniAktualni * 3.4909 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejFabie(Editable objemEditable) {
        fabieAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle metrů
        vzdalenostAktualni = fabieAktualni * 3.96 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejDan(Editable objemEditable) {
        danAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle litrů
        vzdalenostAktualni = danAktualni * 19.684 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejStadiony(Editable objemEditable) {
        stadionyAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle litrů
        vzdalenostAktualni = stadionyAktualni * 101.498 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejGlompy(Editable objemEditable) {
        glompyAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle litrů
        vzdalenostAktualni = glompyAktualni * 1201120.1 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejZemekoule(Editable objemEditable) {
        zemekouleAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle litrů
        vzdalenostAktualni = zemekouleAktualni * 40075000 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejGeldolfy(Editable objemEditable) {
        geldolfyAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle litrů
        vzdalenostAktualni = geldolfyAktualni * (1201120.1 * 1000000)/ koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejBazeny(Editable objemEditable) {
        bazenyAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle metrů
        vzdalenostAktualni = bazenyAktualni * 50 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        vaclavakyAktualni = vzdalenostAktualni / 750 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
        vaclavakyEditText.setText(Cisla.formatuj(vaclavakyAktualni));
    }

    private void pocitejVaclavaky(Editable objemEditable) {
        vaclavakyAktualni = Cisla.parsuj(objemEditable);

        // výpočet podle metrů
        vzdalenostAktualni = vaclavakyAktualni * 750 / koeficientZnacky;
        palceAktualni = vzdalenostAktualni / 0.0254 * koeficientZnacky;
        penisyAktualni = vzdalenostAktualni / 0.1312 * koeficientZnacky;
        schodyAktualni = vzdalenostAktualni / 0.160036 * koeficientZnacky;
        sloniAktualni = vzdalenostAktualni / 3.4909 * koeficientZnacky;
        fabieAktualni = vzdalenostAktualni / 3.96 * koeficientZnacky;
        danAktualni = vzdalenostAktualni / 19.684 * koeficientZnacky;
        stadionyAktualni = vzdalenostAktualni / 101.498 * koeficientZnacky;
        glompyAktualni = vzdalenostAktualni / 1201120.1 * koeficientZnacky;
        zemekouleAktualni = vzdalenostAktualni / 40075000 * koeficientZnacky;
        geldolfyAktualni = vzdalenostAktualni / (1201120.1 * 1000000) * koeficientZnacky;
        bazenyAktualni = vzdalenostAktualni / 50 * koeficientZnacky;

        // a nastavím jako text do polí
        palceEditText.setText(Cisla.formatuj(palceAktualni));
        penisyEditText.setText(Cisla.formatuj(penisyAktualni));
        schodyEditText.setText(Cisla.formatuj(schodyAktualni));
        sloniEditText.setText(Cisla.formatuj(sloniAktualni));
        fabieEditText.setText(Cisla.formatuj(fabieAktualni));
        danEditText.setText(Cisla.formatuj(danAktualni));
        stadionyEditText.setText(Cisla.formatuj(stadionyAktualni));
        glompyEditText.setText(Cisla.formatuj(glompyAktualni));
        zemekouleEditText.setText(Cisla.formatuj(zemekouleAktualni));
        geldolfyEditText.setText(Cisla.formatuj(geldolfyAktualni));
        bazenyEditText.setText(Cisla.formatuj(bazenyAktualni));
        vzdalenostEditText.setText(Cisla.formatuj(vzdalenostAktualni));
    }
}
