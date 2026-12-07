package com.example.mysettings.sub;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mysettings.R;

public class AboutPhoneActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_phone);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
