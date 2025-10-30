package com.example.co2_1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

// This is the main control center for our application.
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // This line tells the Activity to display the layout we created
        // in Part 3, which contains our ShapeView.
        setContentView(R.layout.activity_main);
    }
}
