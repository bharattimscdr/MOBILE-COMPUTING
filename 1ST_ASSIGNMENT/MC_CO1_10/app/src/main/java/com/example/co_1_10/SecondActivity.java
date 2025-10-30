package com.example.co_1_10; // Your package name might be different

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Optional: Set a title on this screen
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Second Screen");
        }
    }
}