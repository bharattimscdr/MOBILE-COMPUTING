package com.example.co_1_4;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

// The rest of the unnecessary imports for ViewCompat, Insets, etc.,
// can now be automatically removed by Android Studio since they aren't used.

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // This line connects your Java code to your XML design
        setContentView(R.layout.activity_main);

        // The problematic ViewCompat block has been removed, fixing the error.
    }
}