package com.example.mysettings;

import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        TextView btnBack = findViewById(R.id.btnBackDisplay);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        TextView tvPercent = findViewById(R.id.tvBrightnessPercent);
        SeekBar seek = findViewById(R.id.seekBrightness);
        if (seek != null && tvPercent != null) {
            seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    tvPercent.setText(progress + "%");
                }
                @Override public void onStartTrackingTouch(SeekBar seekBar) {}
                @Override public void onStopTrackingTouch(SeekBar seekBar) {}
            });
        }
    }
}
