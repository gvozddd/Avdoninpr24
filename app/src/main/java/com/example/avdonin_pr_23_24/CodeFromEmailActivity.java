package com.example.avdonin_pr_23_24;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CodeFromEmailActivity extends AppCompatActivity {

    private EditText etCode;
    private Button btnVerify;
    private TextView tvTimer, tvResend;
    private CountDownTimer countDownTimer;
    private static final long TIMER_DURATION = 60000; // 60 секунд
    private static final long TIMER_INTERVAL = 1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_code_from_email);

        etCode = findViewById(R.id.etCode);
        btnVerify = findViewById(R.id.btnVerify);
        tvTimer = findViewById(R.id.tvTimer);
        tvResend = findViewById(R.id.tvResend);

        startTimer();

        btnVerify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String enteredCode = etCode.getText().toString();
                // Ожидаемый код (в реальном приложении приходит из API)
                String expectedCode = "123456";
                if (enteredCode.equals(expectedCode)) {
                    Toast.makeText(CodeFromEmailActivity.this, "Код верен", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(CodeFromEmailActivity.this, CreatePasswordActivity.class));
                } else {
                    Toast.makeText(CodeFromEmailActivity.this, "Неверный код", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvResend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Здесь можно вызвать метод для повторной отправки кода
                Toast.makeText(CodeFromEmailActivity.this, "Код отправлен повторно", Toast.LENGTH_SHORT).show();
                startTimer();
            }
        });
    }

    private void startTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        tvResend.setVisibility(View.GONE);
        tvTimer.setVisibility(View.VISIBLE);

        countDownTimer = new CountDownTimer(TIMER_DURATION, TIMER_INTERVAL) {
            @Override
            public void onTick(long millisUntilFinished) {
                long seconds = millisUntilFinished / 1000;
                tvTimer.setText("Повторно отправить через " + seconds + " сек");
            }

            @Override
            public void onFinish() {
                tvTimer.setVisibility(View.GONE);
                tvResend.setVisibility(View.VISIBLE);
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}