package com.example.mysettings;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AppInfoActivity extends AppCompatActivity {

    private static final String[][] APP_ENTRIES = {
            {"AHA Games", "13.43 MB", "#FF6D00"},
            {"AI Gallery", "6.73 MB", "#263238"},
            {"Assistant", "1.85 MB", "#4285F4"},
            {"Basic Daydreams", "86.02 kB", "#00897B"},
            {"Calculator", "1.52 MB", "#FFB300"},
            {"Calendar", "14.55 MB", "#1E88E5"},
            {"Camera", "7.79 MB", "#5C6BC0"},
            {"Carlcare", "15.17 MB", "#1976D2"},
            {"Chrome", "16.62 MB", "#EA4335"},
            {"Clock", "36.46 MB", "#3949AB"},
            {"Compass", "49.15 kB", "#7E57C2"},
            {"Contacts", "139 kB", "#1E88E5"},
            {"Digital Wellbeing", "9.24 MB", "#43A047"},
            {"Drive", "15.30 MB", "#0F9D58"},
            {"Duo", "9.83 MB", "#1A73E8"},
            {"Face Unlock", "36.49 MB", "#5E35B1"},
            {"File Manager", "8.20 MB", "#FBC02D"},
            {"FM Radio", "94.21 kB", "#6A1B9A"},
            {"Gboard", "109 MB", "#3F51B5"},
            {"Gmail", "19.16 MB", "#D93025"},
            {"Google", "517 MB", "#4285F4"},
            {"Google Play Music", "18.10 MB", "#EF6C00"},
            {"Google Play services", "523 MB", "#34A853"},
            {"Google Play Store", "311 MB", "#0288D1"},
            {"HiOS Launcher", "19.08 MB", "#2979FF"},
            {"In-screen fingerprint", "57.34 kB", "#8E24AA"},
            {"Instagram", "90.38 MB", "#E1306C"},
            {"Lite", "5.73 MB", "#1877F2"},
            {"Maps", "41.48 MB", "#34A853"},
            {"Messages", "30.38 MB", "#1E88E5"},
            {"My OneApp", "329 MB", "#2E7D32"},
            {"Notebook", "840 kB", "#F9A825"},
            {"Palmstore", "28.36 MB", "#E53935"},
            {"Phoenix", "70.47 MB", "#6A1B9A"},
            {"Phone", "13.45 MB", "#2E7D32"},
            {"Phone Master", "25.64 MB", "#1E88E5"},
            {"Photos", "24.56 MB", "#FB8C00"},
            {"PlayAutoInstall", "83.97 kB", "#00897B"},
            {"Settings", "36.90 MB", "#546E7A"},
            {"SIM Toolkit", "36.37 MB", "#F9A825"},
            {"Sound Recorder", "2.07 MB", "#E53935"},
            {"Tecno Spot", "14.81 MB", "#1565C0"},
            {"Weather", "1.66 MB", "#039BE5"},
            {"WhatsApp", "262 MB", "#25D366"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_info);

        TextView btnBack = findViewById(R.id.btnBackAppInfo);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        LinearLayout container = findViewById(R.id.containerAllApps);
        if (container != null) {
            populateApps(container);
        }
    }

    private void populateApps(LinearLayout container) {
        for (String[] entry : APP_ENTRIES) {
            String name = entry[0];
            String size = entry[1];
            int color = Color.parseColor(entry[2]);

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(20), dp(12), dp(20), dp(12));
            row.setClickable(true);
            row.setFocusable(true);
            row.setOnClickListener(v ->
                    Toast.makeText(this, name + " (" + size + ")", Toast.LENGTH_SHORT).show()
            );

            ImageView badge = new ImageView(this);
            int badgeSize = dp(38);
            LinearLayout.LayoutParams badgeParams = new LinearLayout.LayoutParams(badgeSize, badgeSize);
            badgeParams.setMarginEnd(dp(18));
            badge.setLayoutParams(badgeParams);

            GradientDrawable circle = new GradientDrawable();
            circle.setShape(GradientDrawable.OVAL);
            circle.setColor(color);
            badge.setBackground(circle);
            badge.setImageResource(R.drawable.ic_apps);
            badge.setColorFilter(Color.WHITE);
            badge.setPadding(dp(9), dp(9), dp(9), dp(9));
            row.addView(badge);

            LinearLayout textCol = new LinearLayout(this);
            textCol.setOrientation(LinearLayout.VERTICAL);
            textCol.setLayoutParams(new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            TextView tvName = new TextView(this);
            tvName.setText(name);
            tvName.setTextSize(16f);
            tvName.setTextColor(Color.parseColor("#1C1C1E"));
            textCol.addView(tvName);

            TextView tvSize = new TextView(this);
            tvSize.setText(size);
            tvSize.setTextSize(13f);
            tvSize.setTextColor(Color.parseColor("#8E8E93"));
            tvSize.setPadding(0, dp(2), 0, 0);
            textCol.addView(tvSize);

            row.addView(textCol);
            container.addView(row);
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
                               }
