package com.example.avdonin_pr_23_24;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TextView tvSkip;
    private Button btnNext;
    private TextView indicator1, indicator2, indicator3;
    private OnboardingPagerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);
        viewPager = findViewById(R.id.viewPager);
        tvSkip = findViewById(R.id.tvSkip);
        btnNext = findViewById(R.id.btnNext);
        indicator1 = findViewById(R.id.indicator1);
        indicator2 = findViewById(R.id.indicator2);
        indicator3 = findViewById(R.id.indicator3);
        adapter = new OnboardingPagerAdapter(this);
        viewPager.setAdapter(adapter);
        tvSkip.setOnClickListener(v -> goToLogin());
        btnNext.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();
            if (current < adapter.getItemCount() - 1) {
                viewPager.setCurrentItem(current + 1);
            } else {
                goToLogin();
            }
        });
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateIndicator(position);
                if (position == adapter.getItemCount() - 1) {
                    btnNext.setText(R.string.start);
                } else {
                    btnNext.setText(R.string.next);
                }
            }
        });
        updateIndicator(0);
    }
    private void updateIndicator(int position) {
        indicator1.setTextColor(position == 0 ? Color.WHITE : Color.parseColor("#80FFFFFF"));
        indicator2.setTextColor(position == 1 ? Color.WHITE : Color.parseColor("#80FFFFFF"));
        indicator3.setTextColor(position == 2 ? Color.WHITE : Color.parseColor("#80FFFFFF"));
    }

    private void goToLogin() {
        Intent intent = new Intent(OnboardingActivity.this, LoginNewActivity.class);
        startActivity(intent);
        finish();
    }
}