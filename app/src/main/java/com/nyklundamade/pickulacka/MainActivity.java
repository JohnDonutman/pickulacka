package com.nyklundamade.pickulacka;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.ump.UserMessagingPlatform;
import com.nyklundamade.pickulacka.fragmenty.*;

public class MainActivity extends FragmentActivity {

    private ViewPager2 hlavniViewPager;
    private static final int POCET_FRAGMENTU = 5;
    private BottomNavigationView dolniMenuBottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        nastavOdsazeniOdSystemovychList();

        // Reklamu načteme jen tehdy, když to souhlas uživatele (GDPR/UMP) dovoluje
        AdView bannerAd = findViewById(R.id.adView);
        if (UserMessagingPlatform.getConsentInformation(this).canRequestAds()) {
            Reklamy.nastavTestovaciReklamy();
            AdRequest adRequest = new AdRequest.Builder().build();
            bannerAd.loadAd(adRequest);
        }

        FragmentStateAdapter pagerAdapter = new ScreenSlidePagerAdapter(this);

        dolniMenuBottomNavigation = findViewById(R.id.bottomNavigationDolniMenu);
        dolniMenuBottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.menu_vzdalenost) {
                hlavniViewPager.setCurrentItem(0);
            } else if (itemId == R.id.menu_plocha) {
                hlavniViewPager.setCurrentItem(1);
            } else if (itemId == R.id.menu_cas) {
                hlavniViewPager.setCurrentItem(2);
            } else if (itemId == R.id.menu_objem) {
                hlavniViewPager.setCurrentItem(3);
            } else if (itemId == R.id.menu_ostatni) {
                hlavniViewPager.setCurrentItem(4);
            }
            return true;
        });

        hlavniViewPager = findViewById(R.id.viewPagerHlavni);
        hlavniViewPager.setAdapter(pagerAdapter);
        hlavniViewPager.setPageTransformer(new ZoomOutPageTransformer());
        hlavniViewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                switch (position) {
                    case 0:
                        dolniMenuBottomNavigation.getMenu().findItem(R.id.menu_vzdalenost).setChecked(true);
                        break;
                    case 1:
                        dolniMenuBottomNavigation.getMenu().findItem(R.id.menu_plocha).setChecked(true);
                        break;
                    case 2:
                        dolniMenuBottomNavigation.getMenu().findItem(R.id.menu_cas).setChecked(true);
                        break;
                    case 3:
                        dolniMenuBottomNavigation.getMenu().findItem(R.id.menu_objem).setChecked(true);
                        break;
                    case 4:
                        dolniMenuBottomNavigation.getMenu().findItem(R.id.menu_ostatni).setChecked(true);
                        break;
                }
            }
        });
    }

    /**
     * Od targetSdk 35 kreslí Android aplikaci pod stavový a navigační řádek (edge-to-edge).
     * Obsah proto odsadíme, aby reklama nahoře nezajížděla pod stavový řádek
     * a pole nezakrývala klávesnice. Spodní menu si odsazení řeší samo.
     */
    private void nastavOdsazeniOdSystemovychList() {
        View koren = findViewById(R.id.hlavniLayout);
        View spodniMenu = findViewById(R.id.bottomNavigationDolniMenu);
        ViewCompat.setOnApplyWindowInsetsListener(koren, (v, insets) -> {
            Insets listy = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            boolean klavesniceVidet = insets.isVisible(WindowInsetsCompat.Type.ime());
            int klavesnice = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
            // S klávesnicí se celý obsah (i spodní menu) zvedne přesně o její výšku,
            // bez ní menu leží na spodním okraji a samo se odsadí od navigační lišty.
            v.setPadding(listy.left, listy.top, listy.right, klavesniceVidet ? klavesnice : 0);
            spodniMenu.setPadding(0, 0, 0, klavesniceVidet ? 0 : listy.bottom);
            return insets;
        });
        // Vlastní odsazení menu místo výchozího z knihovny Material, které počítá
        // i s výškou klávesnice a menu pak vyjede vysoko nad ni.
        ViewCompat.setOnApplyWindowInsetsListener(spodniMenu, (v, insets) -> insets);

        // Ikony ve stavovém řádku: tmavé ve světlém režimu, světlé v tmavém
        boolean tmavyRezim = (getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
        WindowInsetsControllerCompat ovladac = WindowCompat.getInsetsController(getWindow(), koren);
        ovladac.setAppearanceLightStatusBars(!tmavyRezim);
        ovladac.setAppearanceLightNavigationBars(!tmavyRezim);
    }

    private static class ScreenSlidePagerAdapter extends FragmentStateAdapter {
        public ScreenSlidePagerAdapter(FragmentActivity fa) {
            super(fa);
        }

        @Override
        public Fragment createFragment(int position) {
            switch (position) {
                case 0: return new VzdalenostFragment();
                case 1: return new PlochaFragment();
                case 2: return new CasFragment();
                case 3: return new ObjemFragment();
                case 4: return new PrdyFragment();
            }
            return null;
        }

        @Override
        public int getItemCount() {
            return POCET_FRAGMENTU;
        }
    }
}