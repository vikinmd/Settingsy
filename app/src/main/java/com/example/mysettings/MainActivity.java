package com.example.mysettings;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindByName("btnNetwork", NetworkInternetActivity.class, null);
        bindByName("btnStorage", StorageActivity.class, null);
        bindByName("btnMemory", MemoryUseActivity.class, null);
        bindByName("btnDisplay", DisplayActivity.class, null);
        bindByName("btnSound", SoundActivity.class, null);
        bindByName("btnSystem", SystemActivity.class, null);

        bindByName("btnConnectedDevices", null, "Connected devices");
        bindByName("btnAppsNotifications", null, "Apps & notifications");
        bindByName("btnAppUpdate", null, "System apps are up to date");
        bindByName("btnBatteryLab", null, "Battery Lab: 57% - 1 day, 14 hr left");
        bindByName("btnSystemNavigation", null, "System navigation");
        bindByName("btnThemeLockscreen", null, "Theme & lockscreen");
        bindByName("btnSecurityLocation", null, "Security & location");
        bindByName("btnAccounts", null, "No accounts added");
        bindByName("btnGameMode", null, "Game mode enabled");
        bindByName("btnSmartPanel", null, "Smart Panel");
        bindByName("btnVoiceBroadcast", null, "Intelligent voice broadcast");
        bindByName("btnMicroIntelligence", null, "Micro intelligence");
        bindByName("btnAccessibility", null, "Accessibility");
        bindByName("btnDigitalWellbeing", null, "Digital Wellbeing");
        bindByName("btnGoogle", null, "Google Services");
        bindByName("btnHiosLab", null, "HiOS Lab");
    }

    private void bindByName(String idName, Class<?> targetActivity, String toastMessage) {
        Resources res = getResources();
        int resId = res.getIdentifier(idName, "id", getPackageName());
        if (resId == 0) return;

        View view = findViewById(resId);
        if (view != null) {
            view.setOnClickListener(v -> {
                if (targetActivity != null) {
                    startActivity(new Intent(this, targetActivity));
                } else if (toastMessage != null) {
                    Toast.makeText(this, toastMessage, Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}
