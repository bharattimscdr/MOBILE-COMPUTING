package com.example.co3_4;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // 1. Keys/Names to use for our "notebook" (Shared Preferences)
    private static final String PREF_NAME = "MyLoginPrefs"; // Name of our notebook file
    private static final String KEY_USERNAME = "username";   // Key to save the username
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn"; // Key to remember if logged in

    private EditText editTextUsername;
    private Button buttonLogin;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Get the "notebook" ready
        // MODE_PRIVATE means only this app can read/write this file
        sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        // *** Check if the user is already logged in ***
        if (sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)) {
            // If isLoggedIn is TRUE, they don't need to log in again.
            // Go straight to the Welcome screen.
            goToWelcomeActivity();
            return; // Stop running the rest of the onCreate method
        }

        // 3. Find the input box and button from the layout
        editTextUsername = findViewById(R.id.editTextUsername);
        buttonLogin = findViewById(R.id.buttonLogin);

        // 4. Set what happens when the button is clicked
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Call the function that handles the login
                attemptLogin();
            }
        });
    }

    private void attemptLogin() {
        // Get the text the user typed
        String username = editTextUsername.getText().toString().trim();

        // Check if the username is empty
        if (username.isEmpty()) {
            Toast.makeText(this, "Please enter a username", Toast.LENGTH_SHORT).show();
            return;
        }

        // 5. Save the information to the "notebook" (Shared Preferences)
        SharedPreferences.Editor editor = sharedPreferences.edit(); // Get the pencil to write
        editor.putString(KEY_USERNAME, username);      // Write the username
        editor.putBoolean(KEY_IS_LOGGED_IN, true);     // Remember they are logged in
        editor.apply();                                // Save the changes immediately

        // 6. Tell the user it worked and go to the next screen
        Toast.makeText(this, "Logged in as " + username + " and credentials saved!", Toast.LENGTH_LONG).show();
        goToWelcomeActivity();
    }

    private void goToWelcomeActivity() {
        // Create a plan to move from this screen (MainActivity) to the next (WelcomeActivity)
        Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
        startActivity(intent); // Start the next screen
        finish(); // Close the Login screen so the user can't press 'Back' to return here
    }
}