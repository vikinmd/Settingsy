package com.example.mysettings;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MemoryUseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_memory_use);
        TextView btnBack = findViewById(R.id.btnBackMemory);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());
    }
}
