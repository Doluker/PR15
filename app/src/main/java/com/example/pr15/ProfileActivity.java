package com.example.pr15;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile);

        TextView exitTv = findViewById(R.id.exit_text);
        ImageView menuIcon = findViewById(R.id.menu_icon);
        ImageView navMain = findViewById(R.id.nav_main);
        ImageView navListen = findViewById(R.id.nav_listen);
        CardView navPhoto = findViewById(R.id.fire);

        if (exitTv != null) {
            exitTv.setOnClickListener(v -> {
                startActivity(new Intent(this, OnboardingActivity.class));
                finishAffinity();
            });
        }
        if(menuIcon != null) menuIcon.setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));
        if(navMain != null) navMain.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        if(navListen != null) navListen.setOnClickListener(v -> startActivity(new Intent(this, ListenActivity.class)));
        if(navPhoto != null) navPhoto.setOnClickListener(v -> startActivity(new Intent(this, PhotoActivity.class)));

    }

}