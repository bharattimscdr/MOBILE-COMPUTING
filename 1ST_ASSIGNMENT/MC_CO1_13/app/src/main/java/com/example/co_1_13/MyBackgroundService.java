// File: app/src/main/java/com.example.co_1_13/MyBackgroundService.java

package com.example.co_1_13; // MUST match your project's package name!

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import android.widget.Toast;

// We extend 'Service' to create a background service.
public class MyBackgroundService extends Service {

    // A tag for logging messages, so we can easily find them in Logcat.
    private static final String TAG = "MyBackgroundService";

    // Handler and Runnable for repeatedly running a task.
    private Handler handler = new Handler();
    private Runnable runnable;
    private int counter = 0;
    private final int DELAY_TIME = 5000; // 5 seconds in milliseconds

    // This method is called when the service is first created.
    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "Service Created!");
        // We use Toast to show a message on the screen.
        Toast.makeText(this, "Background Service Started", Toast.LENGTH_SHORT).show();

        runnable = new Runnable() {
            @Override
            public void run() {
                // The actual background task: Count and log the number.
                counter++;
                Log.d(TAG, "Background Task Running: Counter = " + counter);

                // Tell the handler to run this same task again after 5 seconds.
                handler.postDelayed(this, DELAY_TIME);
            }
        };
    }

    // This is the main entry point. It's called every time a startService() is called.
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Start the repeated task immediately.
        handler.post(runnable);

        // START_STICKY is a signal to Android: "If you kill me, please try to start me again."
        return START_STICKY;
    }

    // This method is called when the service is stopped.
    @Override
    public void onDestroy() {
        super.onDestroy();
        // Stop the repeating task when the service is destroyed so it doesn't leak memory.
        handler.removeCallbacks(runnable);
        Log.d(TAG, "Service Destroyed!");
        Toast.makeText(this, "Background Service Stopped", Toast.LENGTH_SHORT).show();
    }

    // This is for a special type of service (bound service). We don't use it, so we return null.
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}