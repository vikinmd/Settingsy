package com.example.mysettings;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class StorageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_storage);

        TextView tvStorageInfo = findViewById(R.id.tvStorageInfo);
        tvStorageInfo.setText("Internal Storage: 256GB\nUsed: 128GB (50%)\nAvailable: 128GB");
    }
}
