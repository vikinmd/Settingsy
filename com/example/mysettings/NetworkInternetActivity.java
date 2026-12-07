package com.example.mysettings;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NetworkInternetActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_network_internet);

        TextView tvNetworkStatus = findViewById(R.id.tvNetworkStatus);
        tvNetworkStatus.setText("Wi-Fi: Connected\nMobile Data: Enabled\nHotspot: Off");
    }
}
