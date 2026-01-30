package com.izzatinasuha.cathotellocator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Get user name (you can customize this)
        TextView tvUserName = findViewById(R.id.tvUserName);
        tvUserName.setText("Cat Lover"); // You can get this from SharedPreferences later

        // Profile button
        FloatingActionButton btnProfile = findViewById(R.id.btnProfile);
        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        // Map card
        CardView cardMap = findViewById(R.id.cardMap);
        cardMap.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(intent);
        });

        // News card
        CardView cardNews = findViewById(R.id.cardNews);
        cardNews.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, NewsActivity.class);
            startActivity(intent);
        });

        // About card
        CardView cardAbout = findViewById(R.id.cardAbout);
        cardAbout.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AboutActivity.class);
            startActivity(intent);
        });
    }
}