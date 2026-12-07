package com.example.mysettings;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        TextView tvDisplayStatus = findViewById(R.id.tvDisplayStatus);
        tvDisplayStatus.setText("Brightness: 60%\nDark Theme: Enabled\nScreen Timeout: 2 minutes");
    }
}
