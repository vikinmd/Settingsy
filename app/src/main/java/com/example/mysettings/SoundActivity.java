package com.example.mysettings;

import android.app.Activity;
import android.content.Intent;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SoundActivity extends AppCompatActivity {

    private static final int REQ_RINGTONE_1 = 101;
    private static final int REQ_RINGTONE_2 = 102;
    private static final int REQ_NOTIF = 103;
    private static final int REQ_ALARM = 104;

    private TextView tvRingtone1, tvRingtone2, tvNotifSound, tvAlarmSound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sound);

        TextView btnBack = findViewById(R.id.btnBackSound);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        tvRingtone1 = findViewById(R.id.tvRingtone1);
        tvRingtone2 = findViewById(R.id.tvRingtone2);
        tvNotifSound = findViewById(R.id.tvNotifSound);
        tvAlarmSound = findViewById(R.id.tvAlarmSound);

        findViewById(R.id.btnRingtone1).setOnClickListener(v -> openPicker(RingtoneManager.TYPE_RINGTONE, "Phone ringtone 1", REQ_RINGTONE_1));
        findViewById(R.id.btnRingtone2).setOnClickListener(v -> openPicker(RingtoneManager.TYPE_RINGTONE, "Phone ringtone 2", REQ_RINGTONE_2));
        findViewById(R.id.btnNotifSound).setOnClickListener(v -> openPicker(RingtoneManager.TYPE_NOTIFICATION, "Default notification sound", REQ_NOTIF));
        findViewById(R.id.btnAlarmSound).setOnClickListener(v -> openPicker(RingtoneManager.TYPE_ALARM, "Default alarm sound", REQ_ALARM));
    }

    private void openPicker(int type, String title, int reqCode) {
        Intent intent = new Intent(RingtoneManager.ACTION_RINGTONE_PICKER);
        intent.putExtra(RingtoneManager.EXTRA_RINGTONE_TYPE, type);
        intent.putExtra(RingtoneManager.EXTRA_RINGTONE_TITLE, title);
        intent.putExtra(RingtoneManager.EXTRA_RINGTONE_EXISTING_URI, RingtoneManager.getDefaultUri(type));
        startActivityForResult(intent, reqCode);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK && data != null) {
            Uri uri = data.getParcelableExtra(RingtoneManager.EXTRA_RINGTONE_PICKED_URI);
            String name = "Silent";
            if (uri != null) {
                Ringtone rt = RingtoneManager.getRingtone(this, uri);
                if (rt != null) name = rt.getTitle(this);
            }
            if (requestCode == REQ_RINGTONE_1) tvRingtone1.setText(name);
            else if (requestCode == REQ_RINGTONE_2) tvRingtone2.setText(name);
            else if (requestCode == REQ_NOTIF) tvNotifSound.setText(name);
            else if (requestCode == REQ_ALARM) tvAlarmSound.setText(name);
        }
    }
}
