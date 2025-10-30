package com.example.co_1_10; // Your package name might be different

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private ImageView myImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Find the ImageView from the layout by its ID
        myImageView = findViewById(R.id.my_image_view);

        // 2. IMPORTANT: Tell Android that this ImageView should have a Context Menu
        registerForContextMenu(myImageView);

        // Optional: Set a title for the first screen
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Home Screen");
        }
    }

    // 3. This method is called when the Context Menu is being created (just before it shows)
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        // Check if the view is our ImageView (we only have one, but it's good practice)
        if (v.getId() == R.id.my_image_view) {
            // Inflate (load) the menu layout we created earlier
            getMenuInflater().inflate(R.menu.context_menu, menu);
            menu.setHeaderTitle("Image Options"); // Give the menu a title
        }
    }

    // 4. This method is called when a user clicks on an item in the Context Menu
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        // Check which menu item was clicked based on its ID
        if (item.getItemId() == R.id.menu_go_to_second) {

            // Show a small message
            Toast.makeText(this, "Redirecting...", Toast.LENGTH_SHORT).show();

            // Create an Intent to go from MainActivity to SecondActivity
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent); // Start the new screen

            return true; // We handled the click
        }
        return super.onContextItemSelected(item); // Let the parent handle it if it's not ours
    }
}