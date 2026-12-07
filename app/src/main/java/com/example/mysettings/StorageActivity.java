package com.example.mysettings;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class StorageActivity extends AppCompatActivity {

    private LinearLayout layoutOverview;
    private ScrollView layoutDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_storage);

        layoutOverview = findViewById(R.id.layoutStorageOverview);
        layoutDetail = findViewById(R.id.layoutStorageDetail);

        TextView btnBack = findViewById(R.id.btnBackStorage);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> handleBack());
        }

        View rowRam = findViewById(R.id.rowRamSummary);
        if (rowRam != null) {
            rowRam.setOnClickListener(v -> startActivity(new Intent(this, MemoryUseActivity.class)));
        }

        View rowInternal = findViewById(R.id.rowInternalStorage);
        if (rowInternal != null) {
            rowInternal.setOnClickListener(v -> {
                layoutOverview.setVisibility(View.GONE);
                layoutDetail.setVisibility(View.VISIBLE);
            });
        }
    }

    private void handleBack() {
        if (layoutDetail != null && layoutDetail.getVisibility() == View.VISIBLE) {
            layoutDetail.setVisibility(View.GONE);
            layoutOverview.setVisibility(View.VISIBLE);
        } else {
            finish();
        }
    }

    @Override
    public void onBackPressed() {
        handleBack();
    }
}
