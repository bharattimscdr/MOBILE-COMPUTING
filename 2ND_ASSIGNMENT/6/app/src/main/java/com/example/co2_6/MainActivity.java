package com.example.co2_6; // **Change this to your actual package name (e.g., com.timsedr.co2_6)!**

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

public class MainActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1001;
    private FusedLocationProviderClient fusedLocationClient;
    private TextView textViewLatitude;
    private TextView textViewLongitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewLatitude = findViewById(R.id.textViewLatitude);
        textViewLongitude = findViewById(R.id.textViewLongitude);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        fetchLocation();
    }

    private void fetchLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Ask for permission
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            // Permission granted, get location
            getDeviceLocation();
        }
    }

    private void getDeviceLocation() {
        // Safety check required by Android
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            double latitude = location.getLatitude();
                            double longitude = location.getLongitude();

                            textViewLatitude.setText("Latitude: " + String.format("%.6f", latitude));
                            textViewLongitude.setText("Longitude: " + String.format("%.6f", longitude));

                            Toast.makeText(MainActivity.this, "Location Fetched!", Toast.LENGTH_SHORT).show();
                        } else {
                            textViewLatitude.setText("Latitude: Location not found (Set emulator location).");
                            textViewLongitude.setText("Longitude: Location not found.");
                        }
                    }
                });
    }

    // Handles result after user clicks ALLOW or DENY
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, try again
                getDeviceLocation();
            } else {
                // Permission denied
                Toast.makeText(this, "Location permission is required!", Toast.LENGTH_LONG).show();
                textViewLatitude.setText("Latitude: Permission Denied");
                textViewLongitude.setText("Longitude: Permission Denied");
            }
        }
    }
}