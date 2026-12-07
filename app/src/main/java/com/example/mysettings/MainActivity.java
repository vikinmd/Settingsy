package com.example.mysettings;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindSub(R.id.btnNetwork, "network_internet");
        bindSub(R.id.btnConnectedDevices, "connected_devices");
        bindSub(R.id.btnAppsNotifications, "apps_notifications");
        bindSub(R.id.btnAppUpdate, "app_update");
        bindSub(R.id.btnBatteryLab, "battery_lab");
        bindAct(R.id.btnDisplay, DisplayActivity.class);
        bindSub(R.id.btnSystemNavigation, "system_navigation");
        bindSub(R.id.btnThemeLockscreen, "theme_lockscreen");
        bindAct(R.id.btnSound, SoundActivity.class);
        bindAct(R.id.btnStorage, StorageActivity.class);
        bindSub(R.id.btnSecurityLocation, "security_location");
        bindSub(R.id.btnAccounts, "accounts");
        bindSub(R.id.btnGameMode, "game_mode");
        bindSub(R.id.btnSmartPanel, "smart_panel");
        bindSub(R.id.btnVoiceBroadcast, "voice_broadcast");
        bindSub(R.id.btnMicroIntelligence, "micro_intelligence");
        bindSub(R.id.btnAccessibility, "accessibility");
        bindSub(R.id.btnDigitalWellbeing, "digital_wellbeing");
        bindSub(R.id.btnGoogle, "google");
        bindSub(R.id.btnHiosLab, "hios_lab");
        bindAct(R.id.btnSystem, SystemActivity.class);

        EditText etSearch = findViewById(R.id.etSearchSettings);
        LinearLayout listContainer = findViewById(R.id.containerSettingsList);
        if (etSearch != null && listContainer != null) {
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                    String query = s.toString().toLowerCase().trim();
                    for (int i = 0; i < listContainer.getChildCount(); i++) {
                        View child = listContainer.getChildAt(i);
                        if (child.getTag() != null) {
                            String tags = child.getTag().toString().toLowerCase();
                            boolean match = query.isEmpty() || tags.contains(query);
                            child.setVisibility(match ? View.VISIBLE : View.GONE);
                            if (i + 1 < listContainer.getChildCount()) {
                                listContainer.getChildAt(i + 1).setVisibility(match ? View.VISIBLE : View.GONE);
                            }
                        }
                    }
                }
                @Override public void afterTextChanged(Editable s) {}
            });
        }
    }

    private void bindAct(int id, Class<?> cls) {
        View v = findViewById(id);
        if (v != null) v.setOnClickListener(view -> startActivity(new Intent(this, cls)));
    }

    private void bindSub(int id, String key) {
        View v = findViewById(id);
        if (v != null) {
            v.setOnClickListener(view -> {
                Intent i = new Intent(this, SubSettingActivity.class);
                i.putExtra(SubSettingActivity.EXTRA_KEY, key);
                startActivity(i);
            });
        }
    }
}

