package com.example.co2_8;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.content.Context;
import androidx.core.content.res.ResourcesCompat; // For getting custom icon

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MainActivity extends AppCompatActivity {

    private MapView map;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ** 1. Robustness Fix: Set User Agent for OSMDroid Configuration **
        // This is necessary to prevent map tile servers from blocking requests.
        Context ctx = getApplicationContext();
        Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx));
        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_main);

        map = (MapView) findViewById(R.id.map);
        map.setTileSource(TileSourceFactory.MAPNIK); // Set the map style
        map.setMultiTouchControls(true); // Enable zooming

        // --- 2. DEFINE YOUR STATE/AREA COORDINATES (Pimpri, Pune) ---
        // New Latitude and Longitude for Pimpri, Pune, Maharashtra
        double latitude = 18.6277;
        double longitude = 73.8016;

        GeoPoint startPoint = new GeoPoint(latitude, longitude);

        // --- 3. SET THE STARTING LOCATION AND ZOOM ---
        IMapController mapController = map.getController();
        float zoomLevel = 12.0f; // 12.0 is good for a city view
        mapController.setZoom(zoomLevel);
        mapController.setCenter(startPoint);

        // --- 4. ADD A MARKER (PIN) ---
        Marker myMarker = new Marker(map);
        myMarker.setPosition(startPoint);

        // ** Enhancement: Set a custom, more visible icon (using a default Android drawable) **
        // We use the built-in star icon for a clear visual change.
        myMarker.setIcon(ResourcesCompat.getDrawable(getResources(), android.R.drawable.btn_star_big_on, null));

        myMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        myMarker.setTitle("Pimpri, Pune, India"); // Updated area name

        map.getOverlays().add(myMarker);
        map.invalidate(); // Refresh the map with the marker
    }

    // --- 5. Implement lifecycle methods (Crucial for OSMDroid) ---

    @Override
    public void onResume() {
        super.onResume();
        map.onResume(); // Call map's onResume
    }

    @Override
    public void onPause() {
        super.onPause();
        map.onPause(); // Call map's onPause
    }
}
