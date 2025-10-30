package com.example.co_1_9;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast; // Import for showing pop-up messages

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // This is the default EdgeToEdge padding code from your original file
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // ==================================================================================
    // STEP 1: FUNCTION TO DISPLAY THE MENU (INFLATING)
    // ==================================================================================
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Use the MenuInflater to convert the XML file into a visible menu object.
        getMenuInflater().inflate(R.menu.whatsapp_options_menu, menu);

        // Return true to tell Android: "Yes, I have created a menu, please display it."
        return true;
    }

    // ==================================================================================
    // STEP 2: FUNCTION TO HANDLE CLICKS ON MENU ITEMS
    // ==================================================================================
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Get the unique ID of the item that was tapped.
        int id = item.getItemId();

        // Check the ID and show a Toast message for confirmation.
        if (id == R.id.action_search) {
            Toast.makeText(this, "Action: Search Clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_new_group) {
            Toast.makeText(this, "Action: New Group Clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Action: Settings Clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_new_broadcast) {
            Toast.makeText(this, "Action: New Broadcast Clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_linked_devices) {
            Toast.makeText(this, "Action: Linked Devices Clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_starred_messages) {
            Toast.makeText(this, "Action: Starred Messages Clicked!", Toast.LENGTH_SHORT).show();
            return true;
        }

        // If it's none of the items we explicitly handled, let the parent do it.
        return super.onOptionsItemSelected(item);
    }
}