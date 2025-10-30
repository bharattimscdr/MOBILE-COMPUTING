package com.example.co3_3;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // 1. Declare variables for our screen elements
    private EditText etName;
    private Button btnSave;
    private TextView tvSavedName;

    // A unique key to store and retrieve our data (like the name on the sticky note)
    private static final String PREFS_NAME = "MySharedPrefs";
    private static final String KEY_NAME = "saved_user_name";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This connects the Java code to the screen design (activity_main.xml)
        setContentView(R.layout.activity_main);

        // 2. Find the screen elements by their IDs
        etName = findViewById(R.id.et_name);
        btnSave = findViewById(R.id.btn_save);
        tvSavedName = findViewById(R.id.tv_saved_name);

        // 3. Load the previously saved name when the app starts
        loadName();

        // 4. Set what happens when the Save Button is clicked
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Call the function to save the name
                saveName();
            }
        });
    }

    // Function to save the name using Shared Preferences
    private void saveName() {
        // a. Get the name the user typed
        String nameToSave = etName.getText().toString();

        // Check if the name is not empty
        if (nameToSave.isEmpty()) {
            Toast.makeText(this, "Please enter a name first!", Toast.LENGTH_SHORT).show();
            return;
        }

        // b. Get the SharedPreferences file (the sticky note holder)
        // MODE_PRIVATE means only this app can read/write this file
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // c. Get an Editor to start making changes (like opening the sticky note)
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // d. Put the key (KEY_NAME) and the value (nameToSave) into the editor
        editor.putString(KEY_NAME, nameToSave);

        // e. Commit the changes (permanently stick the note to the file)
        editor.apply(); // or editor.commit();

        // f. Update the TextView and show a message
        tvSavedName.setText("Saved Name: " + nameToSave);
        Toast.makeText(this, "Name saved successfully!", Toast.LENGTH_SHORT).show();
    }

    // Function to load the name using Shared Preferences
    private void loadName() {
        // a. Get the SharedPreferences file (the sticky note holder)
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // b. Retrieve the String using the KEY_NAME.
        // The second argument ("Not Saved Yet") is the default value if the key is not found.
        String savedName = sharedPreferences.getString(KEY_NAME, "Not Saved Yet");

        // c. Display the saved name on the screen
        tvSavedName.setText("Saved Name: " + savedName);
    }
}