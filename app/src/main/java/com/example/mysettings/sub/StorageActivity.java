package com.example.mysettings.sub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mysettings.R;

public class StorageActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_storage);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        TextView totalSpace = findViewById(R.id.txtTotalSpace);
        TextView availableSpace = findViewById(R.id.txtAvailableSpace);
        totalSpace.setText("Total space: 256.00 GB");
        availableSpace.setText("51.30 GB");

        View ramCard = findViewById(R.id.cardRamSection);
        TextView ramText = findViewById(R.id.txtRamSpecs);
        ramText.setText("Total RAM: 12.00 GB\nAvailable: 4.25 GB");

        ramCard.setOnClickListener(v -> {
            startActivity(new Intent(this, MemoryUseActivity.class));
        });
    }
}
