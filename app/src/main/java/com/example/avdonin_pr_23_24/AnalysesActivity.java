package com.example.avdonin_pr_23_24;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AnalysesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analyses);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        if (savedInstanceState == null) {
            loadFragment(new AnalysesFragment());
        }

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_analyses) {
                return loadFragment(new AnalysesFragment());
            } else if (id == R.id.nav_results) {
                return loadFragment(new ResultsFragment());
            } else if (id == R.id.nav_orders) {
                return loadFragment(new OrdersFragment());
            } else if (id == R.id.nav_profile) {
                return loadFragment(new ProfileFragment());
            }
            return false;
        });
    }

    private boolean loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
        return true;
    }
}