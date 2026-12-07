package com.example.mysettings;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupNavigation();
    }

    private void setupNavigation() {
        // Primary Functional Sub-Screens
        bindActivity(R.id.btnNetwork, NetworkInternetActivity.class);
        bindActivity(R.id.btnStorage, StorageActivity.class);
        bindActivity(R.id.btnMemory, MemoryUseActivity.class);
        bindActivity(R.id.btnDisplay, DisplayActivity.class);
        bindActivity(R.id.btnSound, SoundActivity.class);
        bindActivity(R.id.btnSystem, SystemActivity.class);

        // Remaining HiOS Menu Items
        bindPlaceholder(R.id.btnConnectedDevices, "Connected devices");
        bindPlaceholder(R.id.btnAppsNotifications, "Apps & notifications");
        bindPlaceholder(R.id.btnAppUpdate, "System apps are up to date");
        bindPlaceholder(R.id.btnBatteryLab, "Battery Lab: 57% - 1 day, 14 hr left");
        bindPlaceholder(R.id.btnSystemNavigation, "System navigation");
        bindPlaceholder(R.id.btnThemeLockscreen, "Theme & lockscreen");
        bindPlaceholder(R.id.btnSecurityLocation, "Security & location");
        bindPlaceholder(R.id.btnAccounts, "No accounts added");
        bindPlaceholder(R.id.btnGameMode, "Game mode enabled");
        bindPlaceholder(R.id.btnSmartPanel, "Smart Panel");
        bindPlaceholder(R.id.btnVoiceBroadcast, "Intelligent voice broadcast");
        bindPlaceholder(R.id.btnMicroIntelligence, "Micro intelligence");
        bindPlaceholder(R.id.btnAccessibility, "Accessibility");
        bindPlaceholder(R.id.btnDigitalWellbeing, "Digital Wellbeing");
        bindPlaceholder(R.id.btnGoogle, "Google Services");
        bindPlaceholder(R.id.btnHiosLab, "HiOS Lab");
    }

    private void bindActivity(int viewId, Class<?> targetActivity) {
        View view = findViewById(viewId);
        if (view != null) {
            view.setOnClickListener(v -> startActivity(new Intent(this, targetActivity)));
        }
    }

    private void bindPlaceholder(int viewId, String label) {
        View view = findViewById(viewId);
        if (view != null) {
            view.setOnClickListener(v -> Toast.makeText(this, label, Toast.LENGTH_SHORT).show());
        }
    }
}
