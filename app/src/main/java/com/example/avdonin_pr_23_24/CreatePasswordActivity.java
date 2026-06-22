package com.example.avdonin_pr_23_24;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class CreatePasswordActivity extends AppCompatActivity {

    private LinearLayout llPinContainer;
    private final List<TextView> pinCells = new ArrayList<>();
    private final StringBuilder pinCode = new StringBuilder();
    private Button btnSkip, btnNext;
    private static final int PIN_LENGTH = 4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_password);

        llPinContainer = findViewById(R.id.llPinContainer);
        btnSkip = findViewById(R.id.btnSkip);
        btnNext = findViewById(R.id.btnNext);

        createPinCells();
        createKeyboard();

        btnSkip.setOnClickListener(v -> {
            startActivity(new Intent(CreatePasswordActivity.this, CreateCardActivity.class));
            finish();
        });

        btnNext.setOnClickListener(v -> {
            Toast.makeText(CreatePasswordActivity.this, "Пароль установлен: " + pinCode.toString(), Toast.LENGTH_SHORT).show();
            startActivity(new Intent(CreatePasswordActivity.this, CreateCardActivity.class));
            finish();
        });
    }

    private void createPinCells() {
        for (int i = 0; i < PIN_LENGTH; i++) {
            TextView cell = new TextView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            params.setMargins(8, 0, 8, 0);
            cell.setLayoutParams(params);
            cell.setGravity(Gravity.CENTER);
            cell.setTextSize(32);
            cell.setBackgroundResource(R.drawable.pin_cell_background);
            cell.setText("");
            cell.setPadding(16, 16, 16, 16);
            llPinContainer.addView(cell);
            pinCells.add(cell);
        }
    }

    private void createKeyboard() {
        LinearLayout llKeyboard = findViewById(R.id.llKeyboard);
        String[] digits = {"1","2","3","4","5","6","7","8","9","0","⌫"};

        for (int i = 0; i < 4; i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER);
            for (int j = 0; j < 3; j++) {
                int index = i * 3 + j;
                if (index < digits.length) {
                    Button btn = new Button(this);
                    btn.setText(digits[index]);
                    btn.setTextSize(24);
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                            0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
                    params.setMargins(8, 8, 8, 8);
                    btn.setLayoutParams(params);
                    btn.setOnClickListener(v -> onDigitClick(btn.getText().toString()));
                    row.addView(btn);
                }
            }
            llKeyboard.addView(row);
        }
    }

    private void onDigitClick(String digit) {
        if (digit.equals("⌫")) {
            if (pinCode.length() > 0) {
                pinCode.deleteCharAt(pinCode.length() - 1);
                updatePinCells();
            }
        } else {
            if (pinCode.length() < PIN_LENGTH) {
                pinCode.append(digit);
                updatePinCells();
            }
        }

        boolean isFull = pinCode.length() == PIN_LENGTH;
        btnNext.setEnabled(isFull);
    }

    private void updatePinCells() {
        for (int i = 0; i < PIN_LENGTH; i++) {
            TextView cell = pinCells.get(i);
            if (i < pinCode.length()) {
                cell.setText(String.valueOf(pinCode.charAt(i)));
                cell.setBackgroundColor(Color.BLUE);
                cell.setTextColor(Color.WHITE);
            } else {
                cell.setText("");
                cell.setBackgroundColor(Color.LTGRAY);
                cell.setTextColor(Color.BLACK);
            }
        }
    }
}