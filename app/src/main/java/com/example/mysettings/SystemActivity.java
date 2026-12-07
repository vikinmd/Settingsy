package com.example.mysettings;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SystemActivity extends AppCompatActivity {

    private ScrollView layoutSystemMain;
    private LinearLayout layoutResetOptions;
    private LinearLayout layoutFactoryResetConfirm;
    private ScrollView layoutAboutPhone;
    private LinearLayout layoutBootScreen;
    private TextView txtBootLogo;
    private TextView txtBootStatus;
    private ProgressBar progressBoot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_system);

        layoutSystemMain = findViewById(R.id.layoutSystemMain);
        layoutResetOptions = findViewById(R.id.layoutResetOptions);
        layoutFactoryResetConfirm = findViewById(R.id.layoutFactoryResetConfirm);
        layoutAboutPhone = findViewById(R.id.layoutAboutPhone);
        layoutBootScreen = findViewById(R.id.layoutBootScreen);
        txtBootLogo = findViewById(R.id.txtBootLogo);
        txtBootStatus = findViewById(R.id.txtBootStatus);
        progressBoot = findViewById(R.id.progressBoot);

        findViewById(R.id.btnBackSystem).setOnClickListener(v -> finish());
        findViewById(R.id.btnResetOptions).setOnClickListener(v -> showOnly(layoutResetOptions));
        findViewById(R.id.btnBackResetOptions).setOnClickListener(v -> showOnly(layoutSystemMain));
        findViewById(R.id.btnFactoryDataReset).setOnClickListener(v -> showOnly(layoutFactoryResetConfirm));
        findViewById(R.id.btnBackFactoryConfirm).setOnClickListener(v -> showOnly(layoutResetOptions));
        findViewById(R.id.btnAboutPhone).setOnClickListener(v -> showOnly(layoutAboutPhone));
        findViewById(R.id.btnBackAboutPhone).setOnClickListener(v -> showOnly(layoutSystemMain));

        Button btnEraseAllData = findViewById(R.id.btnEraseAllData);
        btnEraseAllData.setOnClickListener(v -> startPowerOffReset());
    }

    private void showOnly(View target) {
        layoutSystemMain.setVisibility(View.GONE);
        layoutResetOptions.setVisibility(View.GONE);
        layoutFactoryResetConfirm.setVisibility(View.GONE);
        layoutAboutPhone.setVisibility(View.GONE);
        target.setVisibility(View.VISIBLE);
    }

    private void startPowerOffReset() {
        layoutFactoryResetConfirm.setVisibility(View.GONE);
        layoutBootScreen.setVisibility(View.VISIBLE);
        txtBootStatus.setText("Erasing internal storage...");

        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(() -> txtBootStatus.setText("Shutting down..."), 2000);
        handler.postDelayed(() -> {
            txtBootLogo.setVisibility(View.GONE);
            txtBootStatus.setVisibility(View.GONE);
            progressBoot.setVisibility(View.GONE);
            handler.postDelayed(() -> {
                finishAffinity();
                System.exit(0);
            }, 1500);
        }, 4000);
    }
}
