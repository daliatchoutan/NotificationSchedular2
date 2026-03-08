package com.example.notificationschedular;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class HomeActivity extends AppCompatActivity {
    Button btnCreate, btnView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnCreate = findViewById(R.id.btnCreate);
        btnView = findViewById(R.id.btnView);

        // Navigation to Create Notification Screen
        if (btnCreate != null) {
            btnCreate.setOnClickListener(v ->
                    startActivity(new Intent(this, CreateNotificationActivity.class)));
        }

        // Navigation to View List Screen
        if (btnView != null) {
            btnView.setOnClickListener(v -> {
                Intent intent = new Intent(HomeActivity.this, NotificationListActivity.class);
                startActivity(intent);
            });
        }

        setupNotificationSystem();

        CardView darkModeTab = findViewById(R.id.darkModeTab);
        TextView darkText = findViewById(R.id.darkText);

        // Detect current mode
        int currentMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        boolean isCurrentlyNight = (currentMode == Configuration.UI_MODE_NIGHT_YES);

        if (darkText != null) {
            if (isCurrentlyNight) { darkText.setText(" 🌙 Switch to Dark Mode");

                darkText.setTextColor(Color.parseColor("#4A235A"));
            } else {

                // If it IS currently Night Mode, offer the user to switch to Light
                darkText.setText(" ☀️ Switch to Light Mode");
                darkText.setTextColor(Color.BLACK);

            }
        }

        if (darkModeTab != null) {
            darkModeTab.setOnClickListener(v -> {
                if (isCurrentlyNight) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                } else {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                }
            });
        }
    }

    private void setupNotificationSystem() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            android.app.NotificationChannel channel = new android.app.NotificationChannel(
                    "notify_channel", "Reminder Channel", android.app.NotificationManager.IMPORTANCE_HIGH);
            android.app.NotificationManager manager = getSystemService(android.app.NotificationManager.class);
            if (manager != null) manager.createNotificationChannel(channel);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
    }
}