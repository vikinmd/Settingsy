package com.example.mysettings;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mysettings.sub.*;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EditText searchSettings;
    private SettingsAdapter adapter;
    private List<SettingItem> allItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        searchSettings = findViewById(R.id.searchSettings);
        recyclerView = findViewById(R.id.recyclerViewSettings);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        initItems();

        adapter = new SettingsAdapter(allItems, item -> {
            Intent intent = null;
            switch (item.title) {
                case "Network & internet":
                    intent = new Intent(this, NetworkInternetActivity.class);
                    break;
                case "Connected devices":
                    intent = new Intent(this, ConnectedDevicesActivity.class);
                    break;
                case "Apps & notifications":
                    intent = new Intent(this, AppsNotificationsActivity.class);
                    break;
                case "App update":
                    intent = new Intent(this, AppUpdateActivity.class);
                    break;
                case "Battery lab":
                    intent = new Intent(this, BatteryLabActivity.class);
                    break;
                case "Display":
                    intent = new Intent(this, DisplayActivity.class);
                    break;
                case "System navigation":
                    intent = new Intent(this, SystemNavigationActivity.class);
                    break;
                case "Theme & lockscreen":
                    intent = new Intent(this, ThemeLockscreenActivity.class);
                    break;
                case "Sound":
                    intent = new Intent(this, SoundActivity.class);
                    break;
                case "Storage":
                    intent = new Intent(this, StorageActivity.class);
                    break;
                case "Security & location":
                    intent = new Intent(this, SecurityLocationActivity.class);
                    break;
                case "Accounts":
                    intent = new Intent(this, AccountsActivity.class);
                    break;
                case "Game mode":
                    intent = new Intent(this, GameModeActivity.class);
                    break;
                case "Intelligent voice broadcast":
                    intent = new Intent(this, IntelligentVoiceActivity.class);
                    break;
                case "Micro intelligence":
                    intent = new Intent(this, MicroIntelligenceActivity.class);
                    break;
                case "Accessibility":
                    intent = new Intent(this, AccessibilityActivity.class);
                    break;
                case "Digital Wellbeing":
                    intent = new Intent(this, DigitalWellbeingActivity.class);
                    break;
                case "Google":
                    intent = new Intent(this, GoogleServicesActivity.class);
                    break;
                case "HiOS Lab":
                    intent = new Intent(this, HiosLabActivity.class);
                    break;
                case "System":
                    intent = new Intent(this, SystemActivity.class);
                    break;
            }
            if (intent != null) {
                startActivity(intent);
            }
        });

        recyclerView.setAdapter(adapter);

        searchSettings.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void initItems() {
        allItems = new ArrayList<>();
        allItems.add(new SettingItem("Network & internet", "Wi-Fi, mobile, data usage, hotspot", R.drawable.ic_wifi));
        allItems.add(new SettingItem("Connected devices", "Bluetooth, Cast", R.drawable.ic_devices));
        allItems.add(new SettingItem("Apps & notifications", "Permissions, default apps", R.drawable.ic_apps));
        allItems.add(new SettingItem("App update", "Best place to discover apps", R.drawable.ic_update));
        allItems.add(new SettingItem("Battery lab", "56% - About 1 day, 14 hr left", R.drawable.ic_battery));
        allItems.add(new SettingItem("Display", "Wallpaper, sleep, display of special-shaped screen", R.drawable.ic_display));
        allItems.add(new SettingItem("System navigation", "Key navigation, gesture navigation", R.drawable.ic_navigation));
        allItems.add(new SettingItem("Theme & lockscreen", "Amazing theme/lockscreen ,beautify phone.", R.drawable.ic_theme));
        allItems.add(new SettingItem("Sound", "Volume, vibration, Do Not Disturb", R.drawable.ic_sound));
        allItems.add(new SettingItem("Storage", "19.85% used - 207.30 GB free", R.drawable.ic_storage));
        allItems.add(new SettingItem("Security & location", "Screen lock, fingerprint, Face Unlock", R.drawable.ic_security));
        allItems.add(new SettingItem("Accounts", "No accounts added", R.drawable.ic_accounts));
        allItems.add(new SettingItem("Game mode", "Improve game experience", R.drawable.ic_game));
        allItems.add(new SettingItem("Smart Panel", "Direct access to common functions", R.drawable.ic_smart_panel));
        allItems.add(new SettingItem("Intelligent voice broadcast", "Incoming call, messaging and social events", R.drawable.ic_mic));
        allItems.add(new SettingItem("Micro intelligence", "Quick start, gesture", R.drawable.ic_gesture));
        allItems.add(new SettingItem("Accessibility", "Screen readers, display, interaction controls", R.drawable.ic_accessibility));
        allItems.add(new SettingItem("Digital Wellbeing", "Screen time, app timers, Wind Down", R.drawable.ic_digital_wellbeing));
        allItems.add(new SettingItem("Google", "Services & preferences", R.drawable.ic_google));
        allItems.add(new SettingItem("HiOS Lab", "Try new features", R.drawable.ic_lab));
        allItems.add(new SettingItem("System", "Languages, time, backup, updates", R.drawable.ic_system));
    }

    public static class SettingItem {
        public String title;
        public String subtitle;
        public int iconRes;

        public SettingItem(String title, String subtitle, int iconRes) {
            this.title = title;
            this.subtitle = subtitle;
            this.iconRes = iconRes;
        }
    }

    private static class SettingsAdapter extends RecyclerView.Adapter<SettingsAdapter.ViewHolder> {
        private final List<SettingItem> items;
        private final List<SettingItem> filteredItems;
        private final OnItemClickListener listener;

        public interface OnItemClickListener {
            void onItemClick(SettingItem item);
        }

        public SettingsAdapter(List<SettingItem> items, OnItemClickListener listener) {
            this.items = items;
            this.filteredItems = new ArrayList<>(items);
            this.listener = listener;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_setting_row, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            SettingItem item = filteredItems.get(position);
            holder.title.setText(item.title);
            holder.subtitle.setText(item.subtitle);
            holder.icon.setImageResource(item.iconRes);
            holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
        }

        @Override
        public int getItemCount() {
            return filteredItems.size();
        }

        public void filter(String query) {
            filteredItems.clear();
            if (query.isEmpty()) {
                filteredItems.addAll(items);
            } else {
                String q = query.toLowerCase();
                for (SettingItem item : items) {
                    if (item.title.toLowerCase().contains(q) || item.subtitle.toLowerCase().contains(q)) {
                        filteredItems.add(item);
                    }
                }
            }
            notifyDataSetChanged();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            ImageView icon;
            TextView title, subtitle;

            ViewHolder(View itemView) {
                super(itemView);
                icon = itemView.findViewById(R.id.settingIcon);
                title = itemView.findViewById(R.id.settingTitle);
                subtitle = itemView.findViewById(R.id.settingSubtitle);
            }
        }
    }
}          
                      
