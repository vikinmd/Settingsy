package com.example.mysettings.sub;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mysettings.R;

public class FactoryResetActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_factory_reset);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // When the blue button is pressed, turn off the app/phone instead of resetting[span_4](start_span)[span_4](end_span)
        Button btnResetPhone = findViewById(R.id.btnResetPhone);
        if (btnResetPhone != null) {
            btnResetPhone.setOnClickListener(v -> {
                // Shuts down/exits the application cleanly as requested
                finishAffinity();
                System.exit(0);
            });
        }
    }
}
