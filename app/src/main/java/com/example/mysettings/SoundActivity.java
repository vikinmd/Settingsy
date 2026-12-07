package com.example.mysettings;

import android.content.Context;
import android.database.Cursor;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class SoundActivity extends AppCompatActivity {

    private Ringtone currentPlayingRingtone;
    private final List<String> ringtoneTitles = new ArrayList<>();
    private final List<Uri> ringtoneUris = new ArrayList<>();
    private TextView txtCurrentRingtone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sound);

        txtCurrentRingtone = findViewById(R.id.txtCurrentRingtone);
        ListView listRingtones = findViewById(R.id.listRingtones);
        SeekBar seekRingVolume = findViewById(R.id.seekRingVolume);
        SeekBar seekMediaVolume = findViewById(R.id.seekMediaVolume);

        setupVolumeControls(seekRingVolume, seekMediaVolume);
        loadDeviceRingtones();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_single_choice,
                ringtoneTitles
        );
        listRingtones.setAdapter(adapter);
        listRingtones.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        listRingtones.setOnItemClickListener((parent, view, position, id) -> {
            stopCurrentRingtone();
            Uri selectedUri = ringtoneUris.get(position);
            String selectedTitle = ringtoneTitles.get(position);

            txtCurrentRingtone.setText("Selected: " + selectedTitle);

            currentPlayingRingtone = RingtoneManager.getRingtone(getApplicationContext(), selectedUri);
            if (currentPlayingRingtone != null) {
                currentPlayingRingtone.play();
            }
        });
    }

    private void setupVolumeControls(SeekBar ringSeek, SeekBar mediaSeek) {
        AudioManager audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        if (audioManager == null) return;

        ringSeek.setMax(audioManager.getStreamMaxVolume(AudioManager.STREAM_RING));
        ringSeek.setProgress(audioManager.getStreamVolume(AudioManager.STREAM_RING));
        ringSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    audioManager.setStreamVolume(AudioManager.STREAM_RING, progress, 0);
                }
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        mediaSeek.setMax(audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC));
        mediaSeek.setProgress(audioManager.getStreamVolume(AudioManager.STREAM_MUSIC));
        mediaSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, progress, 0);
                }
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void loadDeviceRingtones() {
        RingtoneManager manager = new RingtoneManager(this);
        manager.setType(RingtoneManager.TYPE_RINGTONE);
        Cursor cursor = manager.getCursor();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String title = cursor.getString(RingtoneManager.TITLE_COLUMN_INDEX);
                Uri uri = manager.getRingtoneUri(cursor.getPosition());
                ringtoneTitles.add(title);
                ringtoneUris.add(uri);
            } while (cursor.moveToNext());
        }
    }

    private void stopCurrentRingtone() {
        if (currentPlayingRingtone != null && currentPlayingRingtone.isPlaying()) {
            currentPlayingRingtone.stop();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopCurrentRingtone();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopCurrentRingtone();
    }
 }
