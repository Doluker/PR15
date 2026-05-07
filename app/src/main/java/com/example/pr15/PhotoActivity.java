package com.example.pr15;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PhotoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo);

        TextView close = findViewById(R.id.btn_close);
        TextView delete = findViewById(R.id.btn_delete);
        if(close != null) close.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        if(delete != null) delete.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
    }
}