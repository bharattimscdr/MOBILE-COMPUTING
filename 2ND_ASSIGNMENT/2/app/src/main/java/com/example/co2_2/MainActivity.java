package com.example.co2_2;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer; // 1. Important: We need this to play audio
import android.os.Bundle;
import android.os.Handler; // 2. Important: We need this to update the SeekBar smoothly
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // 1. Declare our controls and the audio player
    private Button buttonPlay, buttonPause, buttonStop;
    private SeekBar seekBar;
    private MediaPlayer mediaPlayer;

    // Handler helps to run a task (updating the seek bar) repeatedly
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Find the controls from the layout file (activity_main.xml)
        buttonPlay = findViewById(R.id.buttonPlay);
        buttonPause = findViewById(R.id.buttonPause);
        buttonStop = findViewById(R.id.buttonStop);
        seekBar = findViewById(R.id.seekBar);

        // 3. Initialize the MediaPlayer with our audio file
        // *** IMPORTANT: Change 'my_song' to the EXACT name of your MP3 file in the 'raw' folder (e.g., R.raw.tims_audio) ***
        mediaPlayer = MediaPlayer.create(this, R.raw.my_song);

        // 4. Set the max value of the seek bar to the total duration of the song
        if (mediaPlayer != null) {
            seekBar.setMax(mediaPlayer.getDuration());
        }

        // 5. --- Play Button Logic ---
        buttonPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                    mediaPlayer.start(); // Start playing the audio
                    Toast.makeText(MainActivity.this, "Playing Audio", Toast.LENGTH_SHORT).show();
                    updateSeekBar(); // Start updating the seek bar position
                }
            }
        });

        // 6. --- Pause Button Logic ---
        buttonPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    mediaPlayer.pause(); // Pause the audio
                    Toast.makeText(MainActivity.this, "Audio Paused", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 7. --- Stop Button Logic ---
        buttonStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null) {
                    mediaPlayer.stop(); // Stop the audio
                    Toast.makeText(MainActivity.this, "Audio Stopped", Toast.LENGTH_SHORT).show();

                    // Reset the MediaPlayer so it can be played from the start again
                    try {
                        mediaPlayer.prepare();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    seekBar.setProgress(0); // Move seek bar to the beginning
                }
            }
        });

        // 8. --- Seek Bar Logic (Handling user drag) ---
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // If the change came from the user dragging the bar
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress); // Jump to the new position in the song
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Not needed for this simple player
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Not needed for this simple player
            }
        });

        // 9. Reset seek bar when the song finishes playing
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    seekBar.setProgress(0);
                    Toast.makeText(MainActivity.this, "Audio Finished", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    // 10. Runnable (A task) to constantly update the seek bar position
    private Runnable updateSeekBarTime = new Runnable() {
        public void run() {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                int currentPosition = mediaPlayer.getCurrentPosition(); // Current playback position
                seekBar.setProgress(currentPosition);

                // Tell the handler to run this task again after 100 milliseconds
                handler.postDelayed(this, 100);
            }
        }
    };

    // Helper to start the seek bar updates
    private void updateSeekBar() {
        handler.postDelayed(updateSeekBarTime, 100);
    }

    // 11. Clean up when the app is closed (VERY IMPORTANT)
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release(); // Releases the resources (memory, hardware) used by the player
            mediaPlayer = null;
        }
    }
}