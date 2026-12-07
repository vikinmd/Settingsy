package com.example.mysettings;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SystemActivity extends AppCompatActivity {

    private LinearLayout layoutSystemMain;
    private LinearLayout layoutFactoryResetConfirm;
    private LinearLayout layoutBootScreen;
    private TextView txtBootStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_system);

        layoutSystemMain = findViewById(R.id.layoutSystemMain);
        layoutFactoryResetConfirm = findViewById(R.id.layoutFactoryResetConfirm);
        layoutBootScreen = findViewById(R.id.layoutBootScreen);
        txtBootStatus = findViewById(R.id.txtBootStatus);

        View btnResetOptions = findViewById(R.id.btnResetOptions);
        Button btnEraseAllData = findViewById(R.id.btnEraseAllData);

        if (btnResetOptions != null) {
            btnResetOptions.setOnClickListener(v -> {
                layoutSystemMain.setVisibility(View.GONE);
                layoutFactoryResetConfirm.setVisibility(View.VISIBLE);
            });
        }

        if (btnEraseAllData != null) {
            btnEraseAllData.setOnClickListener(v -> startCompleteShutdown());
        }
    }

    private void startCompleteShutdown() {
        layoutFactoryResetConfirm.setVisibility(View.GONE);
        layoutBootScreen.setVisibility(View.VISIBLE);
        txtBootStatus.setText("Erasing internal storage...");

        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(() -> txtBootStatus.setText("Formatting partitions..."), 2000);
        handler.postDelayed(() -> {
            txtBootStatus.setText("");
            handler.postDelayed(() -> {
                finishAffinity();
                System.exit(0);
            }, 1000);
        }, 4500);
    }
}
