package com.example.mysettings.sub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mysettings.R;

public class ResetOptionsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_options);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Clicking Factory data reset takes you to Page 2 (FactoryResetActivity)[span_3](start_span)[span_3](end_span)
        View factoryResetRow = findViewById(R.id.rowFactoryReset);
        if (factoryResetRow != null) {
            factoryResetRow.setOnClickListener(v -> {
                startActivity(new Intent(this, FactoryResetActivity.class));
            });
        }
    }
                              }
