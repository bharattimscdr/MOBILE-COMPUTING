package com.example.co2_4;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.widget.ImageView;

// MainActivity is where all the action happens when the app starts
public class MainActivity extends AppCompatActivity {

    // 1. Declare a variable to hold the animation sequence
    private AnimationDrawable frameAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This connects the Java code to the XML layout (activity_main.xml)
        setContentView(R.layout.activity_main);

        // 2. Find the ImageView component from the layout using its ID
        ImageView animationView = findViewById(R.id.animation_view);

        // 3. Set the background of the ImageView to the animation list XML file.
        // This loads the frames we defined in res/drawable/my_frame_animation.xml
        animationView.setBackgroundResource(R.drawable.my_frame_animation);

        // 4. Get the AnimationDrawable object from the ImageView's background.
        // This lets us control the animation (start, stop).
        frameAnimation = (AnimationDrawable) animationView.getBackground();

        // Note: We do NOT start the animation here. We start it in onWindowFocusChanged
        // to ensure the window is fully ready before the animation plays.
    }

    /**
     * This is a special method that gets called when the activity's window gains or loses focus.
     * We use this to start the animation only when the screen is fully visible and ready.
     *
     * @param hasFocus True if the window has focus (is visible).
     */
    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);

        // 5. Check if the screen is visible (hasFocus is true)
        if (hasFocus) {
            // 6. Start playing the frame-by-frame animation!
            if (frameAnimation != null && !frameAnimation.isRunning()) {
                frameAnimation.start();
            }
        } else {
            // Optional: If the app loses focus (e.g., user opens a notification), stop the animation
            if (frameAnimation != null && frameAnimation.isRunning()) {
                frameAnimation.stop();
            }
        }
    }
}
