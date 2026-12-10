package com.example.mysettings;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SystemActivity extends AppCompatActivity {

    private ScrollView layoutSystemMain;
    private LinearLayout layoutResetOptions;
    private LinearLayout layoutFactoryResetConfirm;
    private ScrollView layoutAboutPhone;
    private FrameLayout layoutBootScreen;
    private TextView txtBootStatus;
    private LinearLayout layoutTecnoScreen;
    private TextView txtTecnoBrand;
    private TextView txtTecnoSub;

    private final Handler bootHandler = new Handler(Looper.getMainLooper());
    private boolean isShuttingDown = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_system);

        layoutSystemMain = findViewById(R.id.layoutSystemMain);
        layoutResetOptions = findViewById(R.id.layoutResetOptions);
        layoutFactoryResetConfirm = findViewById(R.id.layoutFactoryResetConfirm);
        layoutAboutPhone = findViewById(R.id.layoutAboutPhone);
        layoutBootScreen = findViewById(R.id.layoutBootScreen);
        txtBootStatus = findViewById(R.id.txtBootStatus);
        layoutTecnoScreen = findViewById(R.id.layoutTecnoScreen);
        txtTecnoBrand = findViewById(R.id.txtTecnoBrand);
        txtTecnoSub = findViewById(R.id.txtTecnoSub);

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

    private void enterFullScreenImmersive() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(false);
            WindowInsetsController controller = getWindow().getInsetsController();
            if (controller != null) {
                controller.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                controller.setSystemBarsBehavior(
                        WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                );
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                            | View.SYSTEM_UI_FLAG_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            );
        }
    }

    private void startPowerOffReset() {
        if (isShuttingDown) return;
        isShuttingDown = true;

        enterFullScreenImmersive();

        layoutSystemMain.setVisibility(View.GONE);
        layoutResetOptions.setVisibility(View.GONE);
        layoutFactoryResetConfirm.setVisibility(View.GONE);
        layoutAboutPhone.setVisibility(View.GONE);

        layoutBootScreen.setVisibility(View.VISIBLE);
        layoutBootScreen.setBackgroundColor(Color.BLACK);
        layoutTecnoScreen.setVisibility(View.GONE);

        txtBootStatus.setText("Shutting down...");
        txtBootStatus.setAlpha(0f);
        txtBootStatus.setVisibility(View.VISIBLE);
        txtBootStatus.animate().alpha(1f).setDuration(300).start();

        // 1. Fade out "Shutting down..." and go pure black for 5 seconds
        bootHandler.postDelayed(() -> {
            txtBootStatus.animate()
                    .alpha(0f)
                    .setDuration(250)
                    .withEndAction(() -> {
                        txtBootStatus.setVisibility(View.GONE);
                        layoutTecnoScreen.setVisibility(View.GONE);
                        layoutBootScreen.setBackgroundColor(Color.BLACK);
                    })
                    .start();
        }, 1500);

        // 2. After 5 seconds of pure black screen, smoothly animate in TECNO logo for 5 seconds
        bootHandler.postDelayed(() -> {
            txtBootStatus.setVisibility(View.GONE);
            layoutTecnoScreen.setAlpha(0f);
            layoutTecnoScreen.setVisibility(View.VISIBLE);

            txtTecnoBrand.setScaleX(0.92f);
            txtTecnoBrand.setScaleY(0.92f);
            txtTecnoSub.setAlpha(0f);

            layoutTecnoScreen.animate()
                    .alpha(1f)
                    .setDuration(700)
                    .setInterpolator(new DecelerateInterpolator())
                    .start();

            txtTecnoBrand.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(900)
                    .setInterpolator(new DecelerateInterpolator())
                    .start();

            txtTecnoSub.animate()
                    .alpha(1f)
                    .setStartDelay(450)
                    .setDuration(600)
                    .start();
        }, 6750);

        // 3. After 5 seconds of TECNO animation, fade out and switch directly to launcher
        bootHandler.postDelayed(() -> {
            layoutTecnoScreen.animate()
                    .alpha(0f)
                    .setDuration(400)
                    .withEndAction(() -> {
                        Intent homeIntent = new Intent(Intent.ACTION_MAIN);
                        homeIntent.addCategory(Intent.CATEGORY_HOME);
                        homeIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(homeIntent);
                        finishAffinity();
                    })
                    .start();
        }, 11750);
    }

    @Override
    public void onBackPressed() {
        if (isShuttingDown) {
            return;
        }
        if (layoutFactoryResetConfirm.getVisibility() == View.VISIBLE) {
            showOnly(layoutResetOptions);
        } else if (layoutResetOptions.getVisibility() == View.VISIBLE
                || layoutAboutPhone.getVisibility() == View.VISIBLE) {
            showOnly(layoutSystemMain);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        bootHandler.removeCallbacksAndMessages(null);
    }
}
