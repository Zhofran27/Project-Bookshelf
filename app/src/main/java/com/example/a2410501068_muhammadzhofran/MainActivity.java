package com.example.a2410501068_muhammadzhofran;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.a2410501068_muhammadzhofran.fragment.AboutFragment;
import com.example.a2410501068_muhammadzhofran.fragment.FavoritesFragment;
import com.example.a2410501068_muhammadzhofran.fragment.HomeFragment;
import com.example.a2410501068_muhammadzhofran.fragment.SearchFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private FragmentManager fragmentManager;
    private boolean isTablet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fragmentManager = getSupportFragmentManager();

        // Cek apakah tablet atau HP
        isTablet = findViewById(R.id.sidebar) != null;

        if (isTablet) {
            setupTabletNavigation();
        } else {
            setupPhoneNavigation();
        }

        // Load Home by default
        loadFragment(new HomeFragment());
    }

    private void setupPhoneNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        if (bottomNav == null) return;
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                loadFragment(new HomeFragment());
            } else if (id == R.id.nav_favorites) {
                loadFragment(new FavoritesFragment());
            } else if (id == R.id.nav_search) {
                loadFragment(new SearchFragment());
            } else if (id == R.id.nav_about) {
                loadFragment(new AboutFragment());
            }
            return true;
        });
    }

    private void setupTabletNavigation() {
        LinearLayout navHome = findViewById(R.id.nav_home);
        LinearLayout navBrowse = findViewById(R.id.nav_browse);
        LinearLayout navFavorites = findViewById(R.id.nav_favorites);
        LinearLayout navSearch = findViewById(R.id.nav_search);
        LinearLayout navAbout = findViewById(R.id.nav_about);

        if (navHome != null) navHome.setOnClickListener(v -> {
            loadFragment(new HomeFragment());
            setActiveNav(navHome);
        });

        if (navBrowse != null) navBrowse.setOnClickListener(v -> {
            loadFragment(new SearchFragment());
            setActiveNav(navBrowse);
        });

        if (navFavorites != null) navFavorites.setOnClickListener(v -> {
            loadFragment(new FavoritesFragment());
            setActiveNav(navFavorites);
        });

        if (navSearch != null) navSearch.setOnClickListener(v -> {
            loadFragment(new SearchFragment());
            setActiveNav(navSearch);
        });

        if (navAbout != null) navAbout.setOnClickListener(v -> {
            loadFragment(new AboutFragment());
            setActiveNav(navAbout);
        });
    }

    private void setActiveNav(LinearLayout active) {
        int[] ids = {R.id.nav_home, R.id.nav_browse, R.id.nav_favorites, R.id.nav_search, R.id.nav_about};
        for (int id : ids) {
            View v = findViewById(id);
            if (v != null) {
                v.setBackgroundColor(getColor(R.color.color_card));
            }
        }
        active.setBackgroundColor(getColor(R.color.color_surface));
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out);
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
}