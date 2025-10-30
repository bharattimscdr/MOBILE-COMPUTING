package com.example.co3_4;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class WelcomeActivity extends AppCompatActivity {

    // 1. Keys/Names (Must be the exact same as in MainActivity!)
    private static final String PREF_NAME = "MyLoginPrefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";

    private SharedPreferences sharedPreferences;
    private TextView textViewWelcomeUser;
    private Button buttonLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        // 2. Get the "notebook" ready
        sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        // 3. Find the TextView and Button
        textViewWelcomeUser = findViewById(R.id.textViewWelcomeUser);
        buttonLogout = findViewById(R.id.buttonLogout);

        // 4. Load and display the saved username
        displayUserName();

        // 5. Set what happens when the Logout button is clicked
        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logoutUser();
            }
        });
    }

    private void displayUserName() {
        // Read the saved username. The second part ("Guest") is the default value
        // if the key is not found (just in case).
        String savedUsername = sharedPreferences.getString(KEY_USERNAME, "Guest");

        // Change the text on the screen to show the saved username
        textViewWelcomeUser.setText("Hello, " + savedUsername + "!");
    }

    private void logoutUser() {
        // 6. Clear the saved login state
        SharedPreferences.Editor editor = sharedPreferences.edit(); // Get the pencil
        editor.putBoolean(KEY_IS_LOGGED_IN, false); // Say they are NOT logged in anymore
        editor.remove(KEY_USERNAME); // Optional: You can also remove the saved username
        editor.apply(); // Save the changes

        // 7. Tell the user and go back to the Login screen
        Toast.makeText(this, "Logged out successfully!", Toast.LENGTH_SHORT).show();

        // Create a plan to move back to the Login screen
        Intent intent = new Intent(WelcomeActivity.this, MainActivity.class);
        startActivity(intent); // Go back to the Login screen
        finish(); // Close the Welcome screen
    }
}