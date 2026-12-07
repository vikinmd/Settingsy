package com.example.mysettings;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup navigation triggers for settings categories
        findViewById(R.id.layoutStorage).setOnClickListener(v -> 
            startActivity(new Intent(MainActivity.this, StorageActivity.class)));

        findViewById(R.id.layoutMemory).setOnClickListener(v -> 
            startActivity(new Intent(MainActivity.this, MemoryUseActivity.class)));

        findViewById(R.id.layoutNetwork).setOnClickListener(v -> 
            startActivity(new Intent(MainActivity.this, NetworkInternetActivity.class)));

        findViewById(R.id.layoutDisplay).setOnClickListener(v -> 
            startActivity(new Intent(MainActivity.this, DisplayActivity.class)));
    }
  }
