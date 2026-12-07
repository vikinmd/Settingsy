package com.example.mysettings;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SubSettingActivity extends AppCompatActivity {

    public static final String EXTRA_KEY = "setting_key";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sub_setting);

        TextView btnBack = findViewById(R.id.btnBackSub);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        TextView txtTitle = findViewById(R.id.txtSubTitle);
        LinearLayout container = findViewById(R.id.containerSubOptions);

        String key = getIntent().getStringExtra(EXTRA_KEY);
        if (key == null) key = "Settings";

        populateSubsections(key, txtTitle, container);
    }

    private void populateSubsections(String key, TextView titleView, LinearLayout container) {
        switch (key) {
            case "network_internet":
                titleView.setText("Network & Internet");
                addSwitchRow(container, "Wi-Fi", "Not connected", true);
                addInfoRow(container, "Wi-Fi Direct", "");
                addInfoRow(container, "Mobile network", "");
                addInfoRow(container, "SIM cards", "");
                addSwitchRow(container, "Status bar network speed display", "", true);
                addInfoRow(container, "Data usage", "1.18 GB used on Wi-Fi");
                addInfoRow(container, "Hotspot & tethering", "Off");
                addInfoRow(container, "VPN", "");
                addSwitchRow(container, "Airplane mode", "", false);
                addInfoRow(container, "Private DNS", "Off");
                break;

            case "connected_devices":
                titleView.setText("Connected devices");
                addInfoRow(container, "Bluetooth", "");
                addInfoRow(container, "Cast", "");
                addSwitchRow(container, "OTG", "Not connected with the OTG cable for over 10 min, and will turn off automatically", false);
                addInfoRow(container, "Printing", "1 print service on");
                addFooterNote(container, "Turn on Bluetooth to connect to other devices.");
                break;

            case "apps_notifications":
                titleView.setText("Apps & notifications");
                addInfoRow(container, "Assistant", "Hey Google and other Assistant settings");
                addSectionHeader(container, "Recently opened apps");
                addInfoRow(container, "Phone Master", "1 minute ago");
                addInfoRow(container, "HiOS Launcher", "1 minute ago");
                addInfoRow(container, "Instagram", "10 hours ago");
                addInfoRow(container, "AI Gallery", "12 hours ago");
                addInfoRow(container, "Camera", "12 hours ago");
                addActionRow(container, ">   See all 45 apps", "", () ->
                        startActivity(new Intent(this, AppInfoActivity.class)));
                addInfoRow(container, "Screen time", "");
                addInfoRow(container, "Notifications", "On for all apps");
                addInfoRow(container, "Default apps", "Chrome, Phone, Messages");
                break;

            case "app_update":
                titleView.setText("App update");
                addFooterNote(container, "No network available");
                break;

            case "battery_lab":
                titleView.setText("Battery lab");
                addActionRow(container, "56% - About 1 day, 15 hr left", "Tap for One-key cleanup", () ->
                        Toast.makeText(this, "One-key cleanup complete", Toast.LENGTH_SHORT).show());
                addSectionHeader(container, "Power saving");
                addInfoRow(container, "AI smart power saving", "Learn the usage of apps, and restrict power consumption aiming at rarely-used apps");
                addInfoRow(container, "App power consumption management", "Restrict backstage-running mechanism of apps");
                addInfoRow(container, "Professional settings", "");
                addSectionHeader(container, "Battery");
                addInfoRow(container, "Battery usage", "");
                addSwitchRow(container, "Battery percentage", "Show battery percentage on status bar", true);
                break;

            case "system_navigation":
                titleView.setText("System navigation");
                addInfoRow(container, "Key navigation", "Selected · 3-button navigation bar");
                addInfoRow(container, "Gesture navigation", "Swipe from edges to navigate");
                addInfoRow(container, "Mix navigation", "Combine gestures and navigation keys");
                break;

            case "theme_lockscreen":
                titleView.setText("Theme & lockscreen");
                addInfoRow(container, "My theme", "");
                addInfoRow(container, "My wallpaper", "");
                addInfoRow(container, "My DIY", "");
                addInfoRow(container, "My fonts", "");
                addInfoRow(container, "Magazine lockscreen settings", "");
                break;

            case "security_location":
                titleView.setText("Security & location");
                addSectionHeader(container, "Security status");
                addInfoRow(container, "Google Play Protect", "Apps scanned yesterday at 12:46 PM");
                addInfoRow(container, "Security update", "August 5, 2019");
                addInfoRow(container, "Find Hub", "No Google account on this device");
                addSectionHeader(container, "Device security");
                addInfoRow(container, "Screen lock", "Pattern");
                addInfoRow(container, "Fingerprint", "1 fingerprint set up");
                addInfoRow(container, "Face Unlock", "");
                addInfoRow(container, "Smart Lock", "");
                break;

            case "accounts":
                titleView.setText("Accounts");
                addInfoRow(container, "Hi Account", "Hi Account");
                addSectionHeader(container, "Accounts for owner");
                addInfoRow(container, "+   Add account", "");
                addInfoRow(container, "Emergency information", "Info & contacts for owner");
                addSwitchRow(container, "Automatically sync data", "Let apps refresh data automatically", true);
                break;

            case "game_mode":
                titleView.setText("Game mode");
                addSwitchRow(container, "Game mode", "Improve game experience", true);
                addSwitchRow(container, "Game assistant panel", "Slide the panel out from the side of the game interface", true);
                addSectionHeader(container, "Game anti-interference");
                addSwitchRow(container, "Message do not disturb", "Block reminders other than incoming calls and alarms", false);
                addSectionHeader(container, "Other");
                addInfoRow(container, "Advanced settings", "Turn off the automatic brightness adjustment function, the button prevents accidental touch");
                addInfoRow(container, "Game management", "Set the app to open the game mode");
                break;

            case "smart_panel":
                titleView.setText("Smart Panel");
                addSwitchRow(container, "Smart Panel", "Direct access to common functions", true);
                addInfoRow(container, "Panel settings", "Swipe from screen edge to open shortcuts");
                break;

            case "voice_broadcast":
                titleView.setText("Intelligent voice broadcast");
                addFooterNote(container, "Press power key can stop it.");
                addSectionHeader(container, "News Broadcast");
                addSwitchRow(container, "Hot news", "For you", false);
                addSectionHeader(container, "Event Broadcast");
                addSwitchRow(container, "Incoming call", "", false);
                addSwitchRow(container, "SMS", "", false);
                addSectionHeader(container, "Social Information Broadcast");
                addSwitchRow(container, "WhatsApp", "All contacts", false);
                addSwitchRow(container, "Facebook", "", false);
                addSwitchRow(container, "Facebook Messenger", "", false);
                addSwitchRow(container, "Instagram", "", false);
                break;

            case "micro_intelligence":
                titleView.setText("Micro intelligence");
                addSwitchRow(container, "Quick start", "Draw letter on off-screen to launch apps", true);
                addSwitchRow(container, "Tapping wake", "Double tap screen to wake", true);
                addSwitchRow(container, "Flip mute", "Flip phone face down to mute incoming calls", true);
                break;

            case "accessibility":
                titleView.setText("Accessibility");
                addInfoRow(container, "Volume key shortcut", "Off");
                addSectionHeader(container, "Downloaded services");
                addInfoRow(container, "Hi Translate", "On");
                addInfoRow(container, "PhoneMaster Services", "Off");
                addInfoRow(container, "XShare Accessibility", "Off");
                addSectionHeader(container, "Screen readers");
                addInfoRow(container, "Text-to-speech output", "");
                addSectionHeader(container, "Display");
                addInfoRow(container, "Font size", "Small");
                addInfoRow(container, "Magnification", "Off");
                addInfoRow(container, "Color correction", "Off");
                addSwitchRow(container, "Color inversion", "", false);
                addSwitchRow(container, "Large mouse pointer", "", false);
                break;

            case "digital_wellbeing":
                titleView.setText("Digital Wellbeing");
                addInfoRow(container, "TODAY: 5 minutes", "4 Unlocks · 0 Notifications");
                addSectionHeader(container, "Ways to disconnect");
                addInfoRow(container, "Dashboard", "0 app timers set");
                addInfoRow(container, "Wind Down", "Off");
                addSectionHeader(container, "Reduce interruptions");
                addInfoRow(container, "Manage notifications", "");
                break;

            case "google":
                titleView.setText("Google services");
                addInfoRow(container, "Recommended / All services", "Active tab: Recommended");
                addInfoRow(container, "Sign in", "Sign in to your Google Account to get helpful service recommendations");
                addInfoRow(container, "Give feedback", "");
                break;

            case "hios_lab":
                titleView.setText("HiOS Lab");
                addFooterNote(container, "No network available\n\nHiOS Lab provides you with a series of experimental new features and products, to let you experience the scientific achievements of HiOS at the very first time.");
                break;

            default:
                titleView.setText(key);
                addInfoRow(container, "Settings", "Device options");
                break;
        }
    }

  private void addSectionHeader(LinearLayout container, String headerText) {
        TextView header = new TextView(this);
        header.setText(headerText);
        header.setTextSize(13f);
        header.setTextColor(Color.parseColor("#2979FF"));
        header.setPadding(dp(20), dp(16), dp(20), dp(6));
        container.addView(header);
    }

    private void addFooterNote(LinearLayout container, String noteText) {
        TextView note = new TextView(this);
        note.setText(noteText);
        note.setTextSize(13f);
        note.setTextColor(Color.parseColor("#8E8E93"));
        note.setPadding(dp(20), dp(14), dp(20), dp(14));
        container.addView(note);
    }

    private void addSwitchRow(LinearLayout container, String title, String subtitle, boolean checked) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(20), dp(14), dp(20), dp(14));

        LinearLayout textCol = new LinearLayout(this);
        textCol.setOrientation(LinearLayout.VERTICAL);
        textCol.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        row.addView(textCol);

        TextView tvTitle = new TextView(this);
        tvTitle.setText(title);
        tvTitle.setTextSize(16f);
        tvTitle.setTextColor(Color.parseColor("#1C1C1E"));
        textCol.addView(tvTitle);

        if (subtitle != null && !subtitle.isEmpty()) {
            TextView tvSub = new TextView(this);
            tvSub.setText(subtitle);
            tvSub.setTextSize(12f);
            tvSub.setTextColor(Color.parseColor("#8E8E93"));
            tvSub.setPadding(0, dp(2), dp(12), 0);
            textCol.addView(tvSub);
        }

        Switch toggle = new Switch(this);
        toggle.setChecked(checked);
        row.addView(toggle);

        container.addView(row);
    }

    private void addInfoRow(LinearLayout container, String title, String subtitle) {
        addActionRow(container, title, subtitle, () -> {
            String msg = (subtitle != null && !subtitle.isEmpty()) ? title + " — " + subtitle : title;
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        });
    }

    private void addActionRow(LinearLayout container, String title, String subtitle, Runnable action) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(dp(20), dp(14), dp(20), dp(14));
        row.setClickable(true);
        row.setFocusable(true);
        row.setOnClickListener(v -> action.run());

        TextView tvTitle = new TextView(this);
        tvTitle.setText(title);
        tvTitle.setTextSize(16f);
        tvTitle.setTextColor(Color.parseColor("#1C1C1E"));
        row.addView(tvTitle);

        if (subtitle != null && !subtitle.isEmpty()) {
            TextView tvSub = new TextView(this);
            tvSub.setText(subtitle);
            tvSub.setTextSize(12f);
            tvSub.setTextColor(Color.parseColor("#8E8E93"));
            tvSub.setPadding(0, dp(2), 0, 0);
            row.addView(tvSub);
        }

        container.addView(row);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
    }
