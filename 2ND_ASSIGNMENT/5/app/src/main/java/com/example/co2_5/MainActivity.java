package com.example.co2_5;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // 1. Declare the variables for the picture and buttons
    private ImageView targetImage;
    private Button rotateButton, expandButton, shrinkButton, moveButton;

    // Variables to track changes for scaling and moving
    private float currentScale = 1.0f; // Starts at normal size
    private float currentX = 0f;       // Starts at the center (no horizontal movement)
    private float currentY = 0f;       // Starts at the center (no vertical movement)

    // How much to change things
    private static final float ROTATION_STEP = 45f;   // Spin 45 degrees
    private static final float SCALE_STEP = 0.2f;     // Grow/Shrink by 20%
    private static final float MOVE_STEP = 50f;       // Slide by 50 pixels

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This connects the Java code to the screen design (activity_main.xml)
        setContentView(R.layout.activity_main);

        // 2. Find the picture and buttons on the screen using their IDs
        targetImage = findViewById(R.id.image_view_target);
        rotateButton = findViewById(R.id.button_rotate);
        expandButton = findViewById(R.id.button_expand);
        shrinkButton = findViewById(R.id.button_shrink);
        moveButton = findViewById(R.id.button_move);

        // 3. Set up the listeners (telling the buttons what to do)

        // --- ROTATE (Spin) ---
        rotateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the current angle and add 45 degrees to it
                float currentRotation = targetImage.getRotation();
                targetImage.setRotation(currentRotation + ROTATION_STEP);
                showToast("Image spinning! Now at " + targetImage.getRotation() + " degrees.");
            }
        });

        // --- EXPAND (Grow) ---
        expandButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Increase the scale factor
                currentScale += SCALE_STEP;

                // Apply the new scale to both width (X) and height (Y)
                targetImage.setScaleX(currentScale);
                targetImage.setScaleY(currentScale);
                showToast("Image growing! New size: " + String.format("%.1fx", currentScale));
            }
        });

        // --- SHRINK ---
        shrinkButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Only shrink if we are still large enough (don't disappear!)
                if (currentScale > SCALE_STEP) {
                    currentScale -= SCALE_STEP;

                    // Apply the new, smaller scale
                    targetImage.setScaleX(currentScale);
                    targetImage.setScaleY(currentScale);
                    showToast("Image shrinking! New size: " + String.format("%.1fx", currentScale));
                } else {
                    showToast("Cannot shrink further!");
                }
            }
        });

        // --- MOVE (Slide) ---
        moveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Change the position offset (it will move right and down a little each time)
                currentX += MOVE_STEP;
                currentY += MOVE_STEP / 2; // Move half as much vertically

                // Apply the new position
                targetImage.setTranslationX(currentX); // Moves horizontally
                targetImage.setTranslationY(currentY); // Moves vertically
                showToast("Image sliding down and right!");

                // Extra logic: If it moves too far, reset it to the center
                if (currentX > 300f) { // Arbitrary limit, change if needed
                    currentX = 0f;
                    currentY = 0f;
                    targetImage.setTranslationX(currentX);
                    targetImage.setTranslationY(currentY);
                    showToast("Image reset to starting position!");
                }
            }
        });
    }

    /**
     * Helper function to show a small message at the bottom of the screen (Toast)
     */
    private void showToast(String message) {
        Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
    }
}
