package com.example.jg;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class StartActivity extends AppCompatActivity {

    private Button signInButtonStart, signUpButtonStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        signInButtonStart = findViewById(R.id.signInButtonStart);
        signUpButtonStart = findViewById(R.id.signUpButtonStart);

        signInButtonStart.setOnClickListener(v -> {
            Intent intent = new Intent(StartActivity.this, LoginActivity.class);
            startActivity(intent);
        });

        signUpButtonStart.setOnClickListener(v -> {
            Intent intent = new Intent(StartActivity.this, SignUpActivity.class);
            startActivity(intent);
        });
    }
}