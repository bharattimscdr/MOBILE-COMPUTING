// File: app/src/main/java/com.example.co_1_13/MainActivity.java

package com.example.co_1_13;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Load the layout we designed in Step 3
        setContentView(R.layout.activity_main);
    }

    // This function is linked to the "Start" button in activity_main.xml
    public void startServiceHandler(View view) {
        // We create a message (Intent) that points to our service class.
        Intent serviceIntent = new Intent(this, MyBackgroundService.class);

        // We ask the Android system to start this service.
        startService(serviceIntent);

        Toast.makeText(this, "Attempting to Start Service...", Toast.LENGTH_SHORT).show();
    }

    // This function is linked to the "Stop" button in activity_main.xml
    public void stopServiceHandler(View view) {
        // We create a message (Intent) that points to our service class.
        Intent serviceIntent = new Intent(this, MyBackgroundService.class);

        // We ask the Android system to stop this service.
        // It calls the onDestroy() method in MyBackgroundService.
        stopService(serviceIntent);

        Toast.makeText(this, "Attempting to Stop Service...", Toast.LENGTH_SHORT).show();
    }
}