package com.example.mysettings;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MemoryUseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_memory_use);

        TextView tvMemoryStatus = findViewById(R.id.tvMemoryStatus);
        tvMemoryStatus.setText("Total RAM: 8GB\nAvailable RAM: 4.2GB\nApp Memory Usage: 320MB");
    }
}
