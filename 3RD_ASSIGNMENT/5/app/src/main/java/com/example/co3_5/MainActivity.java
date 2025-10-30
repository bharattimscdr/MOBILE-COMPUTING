package com.example.co3_5;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest; // Needed for Manifest.permission
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btn_on, btn_off;
    BluetoothAdapter bluetoothAdapter;

    private static final int REQUEST_ENABLE_BT = 1;
    // 🔑 New Request Code for Runtime Permission
    private static final int REQUEST_BLUETOOTH_CONNECT_PERMISSION = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn_on = findViewById(R.id.btn_turn_on);
        btn_off = findViewById(R.id.btn_turn_off);

        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

        if (bluetoothAdapter == null) {
            Toast.makeText(this, "Bluetooth not supported on this device.", Toast.LENGTH_LONG).show();
            btn_on.setEnabled(false);
            btn_off.setEnabled(false);
            return; // Stop if no Bluetooth
        }

        // 6. What happens when we click the "Turn ON" button
        btn_on.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Check and request permission first
                checkBluetoothConnectPermission(true); // 'true' means: if permission granted, turn ON
            }
        });

        // 7. What happens when we click the "Turn OFF" button
        btn_off.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Check and request permission first
                checkBluetoothConnectPermission(false); // 'false' means: if permission granted, turn OFF
            }
        });
    }

    // ⭐ New Method to Handle Runtime Permission Check
    private void checkBluetoothConnectPermission(boolean turnOn) {
        // We only need to check runtime permissions for Android 12 (API 31) and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) { // S is for Snow Cone (API 31)
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT)
                    != PackageManager.PERMISSION_GRANTED) {

                // Permission is NOT granted, so we ask the user now
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.BLUETOOTH_CONNECT},
                        REQUEST_BLUETOOTH_CONNECT_PERMISSION);
                // We stop here. The operation continues in onRequestPermissionsResult
                return;
            }
        }

        // Permission is granted (or we are on an older Android version), so proceed!
        performBluetoothOperation(turnOn);
    }

    // ⚙️ Core Logic for Turning Bluetooth ON/OFF
    private void performBluetoothOperation(boolean turnOn) {
        try {
            if (turnOn) {
                // Logic for Turning ON
                if (bluetoothAdapter.isEnabled()) {
                    Toast.makeText(MainActivity.this, "Bluetooth is already ON 🟢", Toast.LENGTH_SHORT).show();
                } else {
                    // This intent shows the user a system dialog to confirm turning on
                    Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                    startActivityForResult(enableBtIntent, REQUEST_ENABLE_BT);
                }
            } else {
                // Logic for Turning OFF
                if (!bluetoothAdapter.isEnabled()) {
                    Toast.makeText(MainActivity.this, "Bluetooth is already OFF 🔴", Toast.LENGTH_SHORT).show();
                } else {
                    // This call requires the BLUETOOTH_CONNECT permission and can throw a SecurityException
                    bluetoothAdapter.disable();
                    Toast.makeText(MainActivity.this, "Bluetooth turned OFF 🔴", Toast.LENGTH_SHORT).show();
                }
            }
        } catch (SecurityException e) {
            // This catches the potential exception if the user rejected the permission
            // but the code tried to run anyway (rare, but good practice)
            Toast.makeText(this, "Permission denied by system. Please check app settings.", Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }


    // 📝 This method is called after the user responds to the permission pop-up
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_BLUETOOTH_CONNECT_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission was granted, now we need to know what to do (turn ON or OFF)
                // Since the original call came from a button click, we need to re-ask the user what they want.
                // For simplicity, we'll just show a success message.
                // For a perfect app, you'd store the original intention (turnOn/turnOff) before requesting permission.
                Toast.makeText(this, "Bluetooth Permission GRANTED. Tap the button again to proceed.", Toast.LENGTH_LONG).show();
            } else {
                // Permission denied
                Toast.makeText(this, "Bluetooth Permission DENIED. Cannot perform operation.", Toast.LENGTH_LONG).show();
            }
        }
    }
}