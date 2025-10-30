package com.example.co1_1;

import android.util.Log; // ⬅️ THIS is the import for the Log tool
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // ⬅️ STEP 1: Define a unique TAG for filtering logs
    private static final String TAG = "CO1_1_LifeCycle";

    // ----------------------------------------------------
    // ACTIVITY LIFE CYCLE METHODS START HERE
    // ----------------------------------------------------

    /** 1. onCreate(): Called when the activity is first created. */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ⬅️ STEP 2: Add the log message for onCreate()
        Log.d(TAG, "1. onCreate() - Activity is being created.");

        // This is the new template code. Leave it as is.
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    /** 2. onStart(): Called when the activity is becoming visible to the user. */
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "2. onStart() - Activity is becoming visible.");
    }

    /** 3. onResume(): Called when the activity is visible and the user can interact with it. */
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "3. onResume() - Activity is now visible and running.");
    }

    /** 4. onPause(): Called when the activity is partially obscured by another activity. */
    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "4. onPause() - Another activity is taking focus (but this one is still visible).");
    }

    /** 5. onStop(): Called when the activity is no longer visible to the user. */
    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "5. onStop() - Activity is no longer visible.");
    }

    /** 6. onRestart(): Called after the activity has been stopped, before it is started again. */
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "6. onRestart() - Activity is starting again after being stopped.");
    }

    /** 7. onDestroy(): The final call, before the activity is destroyed. */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "7. onDestroy() - Activity is about to be completely destroyed/closed.");
    }
}