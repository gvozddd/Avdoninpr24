package com.example.avdonin_pr_23_24;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateCardActivity extends AppCompatActivity {

    private EditText etFullName, etBirthDate, etPolicyNumber;
    private Button btnCreateCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_card);

        etFullName = findViewById(R.id.etFullName);
        etBirthDate = findViewById(R.id.etBirthDate);
        etPolicyNumber = findViewById(R.id.etPolicyNumber);
        btnCreateCard = findViewById(R.id.btnCreateCard);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                boolean allFilled = !TextUtils.isEmpty(etFullName.getText()) &&
                        !TextUtils.isEmpty(etBirthDate.getText()) &&
                        !TextUtils.isEmpty(etPolicyNumber.getText());
                btnCreateCard.setEnabled(allFilled);
            }
        };

        etFullName.addTextChangedListener(watcher);
        etBirthDate.addTextChangedListener(watcher);
        etPolicyNumber.addTextChangedListener(watcher);
        btnCreateCard.setOnClickListener(v -> {
            Toast.makeText(CreateCardActivity.this, "Карта создана", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}