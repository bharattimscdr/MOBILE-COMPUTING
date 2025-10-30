package com.example.co_1_12;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // 1. Declare our special screen parts (Widgets)
    private TextView resizableTextView;
    private SeekBar fontSizeSeekBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This line connects the Java code to the XML layout (the screen design)
        setContentView(R.layout.activity_main);

        // 2. Find the parts on the screen using their IDs (names)
        resizableTextView = findViewById(R.id.resizableTextView);
        fontSizeSeekBar = findViewById(R.id.fontSizeSeekBar);

        // Optional: Set the initial size of the text to match the SeekBar's start progress
        // R.id.fontSizeSeekBar was set to progress="30" in XML.
        resizableTextView.setTextSize(fontSizeSeekBar.getProgress());

        // 3. Tell the SeekBar what to do when someone slides it!
        fontSizeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            /**
             * This method is called repeatedly while the user is dragging the slider.
             * @param seekBar The SeekBar that was changed.
             * @param progress The new value of the progress (0 to 100).
             * @param fromUser True if the change was initiated by the user.
             */
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // We need a size that isn't zero, so let's make sure 'progress' is at least a small number (e.g., 10)
                int newSize = progress;
                if (newSize < 10) {
                    newSize = 10; // Prevent the text from becoming too tiny or disappearing
                }

                // 4. Change the size of the TextView! This is the main action.
                // We use (float)newSize to use the textSize() method correctly.
                resizableTextView.setTextSize((float) newSize);
            }

            // Methods we must include, even if we don't use them for this practical
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // This is called when the user first touches the slider
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // This is called when the user lifts their finger off the slider
            }
        });
    }
}