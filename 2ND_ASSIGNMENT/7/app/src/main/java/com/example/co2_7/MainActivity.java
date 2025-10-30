package com.example.co2_7;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // These are like nicknames for the things on our screen
    private Button btnGetLocation;
    private TextView tvCoordinates;
    private TextView tvAddress;

    // A special number to remember our location permission request
    private static final int LOCATION_PERMISSION_CODE = 100;

    // This thing helps us manage getting the location from the phone's GPS/Wi-Fi
    private LocationManager locationManager;
    // This thing helps us listen for location updates
    private LocationListener locationListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Connect the Java code to the screen design
        setContentView(R.layout.activity_main);

        // Connect the nicknames to the actual items on the screen (by their IDs)
        btnGetLocation = findViewById(R.id.btnGetLocation);
        tvCoordinates = findViewById(R.id.tvCoordinates);
        tvAddress = findViewById(R.id.tvAddress);

        // Prepare the Location Manager and Listener
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        locationListener = new MyLocationListener();


        // Make the button do something when clicked
        btnGetLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // First, check if we have permission to know the location
                checkLocationPermission();
            }
        });
    }

    // A special function to check if we have permission
    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            // We don't have permission! Let's ask the user now.
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION},
                    LOCATION_PERMISSION_CODE);
        } else {
            // We already have permission, so let's start finding the location!
            startLocationUpdates();
        }
    }

    // A special function that runs after the user says YES or NO to the permission
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // The user said YES! Now we can start finding the location.
                startLocationUpdates();
            } else {
                // The user said NO! We can't find the location.
                Toast.makeText(this, "Location permission denied. Cannot fetch location.", Toast.LENGTH_LONG).show();
                tvCoordinates.setText("Coordinates: Permission Denied");
                tvAddress.setText("Address (Reverse Geocoding): Cannot fetch address");
            }
        }
    }


    // This function is where we actually ask the phone for location updates
    private void startLocationUpdates() {
        // We must check the permission again for the system's peace of mind
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // This case should be covered by checkLocationPermission, but is a safety net
            return;
        }

        // 1. Show the user that we are busy
        Toast.makeText(this, "Fetching location... Please wait.", Toast.LENGTH_SHORT).show();
        tvCoordinates.setText("Coordinates: Searching...");

        // 2. Ask the LocationManager to give us a location.
        // We ask for updates every 1000 milliseconds (1 second) or if the location moves 1 meter.
        locationManager.requestLocationUpdates(
                LocationManager.GPS_PROVIDER,
                1000, // minTime: minimum time interval between location updates, in milliseconds
                1,    // minDistance: minimum distance between location updates, in meters
                locationListener
        );
        // We also check the Network provider (Wi-Fi/Cell towers) for a quicker, though less precise, fix
        locationManager.requestLocationUpdates(
                LocationManager.NETWORK_PROVIDER,
                1000,
                1,
                locationListener
        );
    }

    // We stop listening for location updates when the app closes to save battery
    @Override
    protected void onPause() {
        super.onPause();
        // Remove the location listener to stop updates
        if (locationManager != null) {
            locationManager.removeUpdates(locationListener);
        }
    }


    // ----------------------------------------------------------------------------------
    // LocationListener Class (The actual worker that receives the location)
    // ----------------------------------------------------------------------------------

    // This is a special helper class that waits for the location to be found
    private class MyLocationListener implements LocationListener {

        @Override
        public void onLocationChanged(Location location) {
            // This runs as soon as the phone finds a location!

            // 1. Get the numbers (Latitude and Longitude)
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();

            // 2. Display the numbers on the screen
            String coords = String.format(Locale.getDefault(),
                    "Latitude: %.6f\nLongitude: %.6f", latitude, longitude);
            tvCoordinates.setText("Coordinates: \n" + coords);


            // 3. ✨ Reverse Geocoding: Turn the numbers into an address! ✨
            getAddressFromCoordinates(latitude, longitude);

            // 4. Important: Stop listening for location updates immediately
            //    after the first good fix to save battery!
            if (locationManager != null) {
                locationManager.removeUpdates(this);
            }
        }

        // This function does the magic of turning numbers (Lat/Lon) into a street address
        private void getAddressFromCoordinates(double latitude, double longitude) {
            // Geocoder is the special tool for Reverse Geocoding
            Geocoder geocoder = new Geocoder(MainActivity.this, Locale.getDefault());
            String fullAddress = "Address not found or network error.";

            try {
                // Ask the Geocoder to find up to 1 address for these coordinates
                List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);

                if (addresses != null && addresses.size() > 0) {
                    Address returnedAddress = addresses.get(0);
                    StringBuilder strReturnedAddress = new StringBuilder("");

                    // Loop through all the lines of the address and build a nice string
                    for (int i = 0; i <= returnedAddress.getMaxAddressLineIndex(); i++) {
                        strReturnedAddress.append(returnedAddress.getAddressLine(i)).append("\n");
                    }
                    fullAddress = strReturnedAddress.toString().trim();
                }
            } catch (IOException e) {
                // If the Geocoder can't connect to the internet, this happens
                e.printStackTrace();
                fullAddress = "Cannot connect to Geocoding service (Check Internet).";
            }

            // Show the final address on the screen
            tvAddress.setText("Address (Reverse Geocoding): \n" + fullAddress);
            Toast.makeText(MainActivity.this, "Location and Address Found!", Toast.LENGTH_SHORT).show();
        }

        // The following functions are required by LocationListener, but we don't need them for this simple app
        @Override
        public void onStatusChanged(String provider, int status, Bundle extras) {}
        @Override
        public void onProviderEnabled(String provider) {}
        @Override
        public void onProviderDisabled(String provider) {
            // Show a message if GPS is turned off
            Toast.makeText(MainActivity.this, "Please turn on GPS/Location services!", Toast.LENGTH_LONG).show();
        }
    }
}