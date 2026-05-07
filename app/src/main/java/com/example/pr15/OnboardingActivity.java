package com.example.pr15;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        Button loginBtn = findViewById(R.id.login_button);
        TextView registerTv = findViewById(R.id.register_text);

        loginBtn.setOnClickListener(v -> {
            startActivity(new Intent(OnboardingActivity.this, LoginActivity.class));
        });

        registerTv.setOnClickListener(v -> {
            startActivity(new Intent(OnboardingActivity.this, RegisterActivity.class));
        });
    }
}