package com.example.pr15;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private CardView lastSelectedCard = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ImageView menuIcon = findViewById(R.id.menu_icon);
        ImageView avatar = findViewById(R.id.avatar);
        ImageView navListen = findViewById(R.id.nav_listen);
        ImageView navProfile = findViewById(R.id.nav_profile);
        menuIcon.setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));
        avatar.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        if(navListen != null) navListen.setOnClickListener(v -> startActivity(new Intent(this, ListenActivity.class)));
        if(navProfile != null) navProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        setupMoodButton(R.id.mood_calm, "Спокойным");
        setupMoodButton(R.id.mood_relax, "Расслабленным");
        setupMoodButton(R.id.mood_focus, "Сосредоточенным");
        setupMoodButton(R.id.mood_anxious, "Взволнованым");
    }

    private void setupMoodButton(int id, String moodName) {
        CardView card = findViewById(id);
        if (card == null) return;

        card.setOnClickListener(v -> {
            if (lastSelectedCard != null) {
                lastSelectedCard.setCardBackgroundColor(getResources().getColor(R.color.card_white));
            }
            card.setCardBackgroundColor(getResources().getColor(R.color.plus_green));
            lastSelectedCard = card;

            Toast.makeText(this, "Вы чувствуете себя " + moodName, Toast.LENGTH_LONG).show();
        });
    }
}