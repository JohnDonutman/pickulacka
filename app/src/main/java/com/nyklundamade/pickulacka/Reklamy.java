package com.nyklundamade.pickulacka;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;

import android.content.Context;

import java.util.Collections;

/**
 * Nastavení reklam a souhlasu GDPR, které se liší mezi ladicí a ostrou verzí.
 * <p>
 * V ladicí verzi (debug build) se na testovacím telefonu zobrazují testovací reklamy
 * (na ostré se při vývoji nesmí klikat – AdMob by účet mohl zablokovat)
 * a formulář souhlasu se vynutí, jako by byl telefon v EU.
 * ID testovacího telefonu je v app/build.gradle.kts (TEST_DEVICE_ID).
 */
public final class Reklamy {

    private Reklamy() {
    }

    private static boolean jeTestovaciZarizeni() {
        return BuildConfig.DEBUG && !BuildConfig.TEST_DEVICE_ID.isEmpty();
    }

    /** Musí se zavolat před prvním načtením reklamy. */
    public static void nastavTestovaciReklamy() {
        if (jeTestovaciZarizeni()) {
            MobileAds.setRequestConfiguration(new RequestConfiguration.Builder()
                    .setTestDeviceIds(Collections.singletonList(BuildConfig.TEST_DEVICE_ID))
                    .build());
        }
    }

    public static ConsentRequestParameters parametrySouhlasu(Context context) {
        ConsentRequestParameters.Builder builder = new ConsentRequestParameters.Builder()
                .setTagForUnderAgeOfConsent(false);
        if (jeTestovaciZarizeni()) {
            builder.setConsentDebugSettings(new ConsentDebugSettings.Builder(context)
                    .setDebugGeography(ConsentDebugSettings.DebugGeography.DEBUG_GEOGRAPHY_EEA)
                    .addTestDeviceHashedId(BuildConfig.TEST_DEVICE_ID)
                    .build());
        }
        return builder.build();
    }
}
