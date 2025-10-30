package com.example.co_1_14;

// Imports needed for Activities, Buttons, and Fragments
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager; // Helper to manage fragments
import androidx.fragment.app.FragmentTransaction; // Helper to add/remove/replace fragments

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private Button showFragmentButton; // Declare a variable for the button

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Connects to the activity_main.xml design

        // 6.1: Connect the Java variable to the actual Button using its ID
        showFragmentButton = findViewById(R.id.btn_show_fragment);

        // 6.2: Set what happens when the button is clicked (the 'OnClickListener')
        showFragmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // When clicked, run our special method
                addMessageFragment();
            }
        });
    }

    // 6.3: The special method to add the Fragment into the container
    private void addMessageFragment() {

        // 6.3.1: Get the Fragment Manager (the boss that handles fragments)
        FragmentManager fragmentManager = getSupportFragmentManager();

        // 6.3.2: Start a transaction (like saying "I'm about to do a big change!")
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        // 6.3.3: Create a brand new MessageFragment object
        MessageFragment messageFragment = new MessageFragment();

        // 6.3.4: The main action: Take the empty box (R.id.fragment_container)
        // and put (replace) our Fragment (messageFragment) inside it.
        fragmentTransaction.replace(R.id.fragment_container, messageFragment);

        // 6.3.5: Optional: Add this so the user can press the device's back button
        // to remove the fragment and go back to the state before the click.
        fragmentTransaction.addToBackStack(null);

        // 6.3.6: FINISH! Commit the transaction to make the change happen on the screen
        fragmentTransaction.commit();

        // Optional: Hide the button so it can't be clicked again while the fragment is showing
        showFragmentButton.setVisibility(View.GONE);
    }
}