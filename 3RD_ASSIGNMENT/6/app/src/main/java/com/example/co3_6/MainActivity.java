package com.example.co3_6;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

/**
 * This activity handles the user registration form.
 */
public class MainActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Connect the Java variables to the boxes in the XML layout
        etName = findViewById(R.id.editTextName);
        etEmail = findViewById(R.id.editTextEmail);
        etPassword = findViewById(R.id.editTextPassword);

        // 2. Initialize our Database Helper
        dbHelper = new DatabaseHelper(this);
    }

    /**
     * This method is called when the "Register User" button is clicked (from the XML).
     */
    public void registerUser(View view) {
        // Get the text from the boxes
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // 1. Basic validation (check if boxes are empty)
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. Create the User object
        // We use '0' for the ID because the database will automatically generate the real ID.
        User newUser = new User(0, name, email, password);

        // 3. Save the User into the database
        boolean success = dbHelper.addUser(newUser);

        // 4. Show a message based on success or failure
        if (success) {
            Toast.makeText(this, "Registration Successful! Data saved in SQLite.", Toast.LENGTH_LONG).show();
            // Clear the boxes for the next entry
            etName.setText("");
            etEmail.setText("");
            etPassword.setText("");
        } else {
            // This usually means the email already exists (because we set it to UNIQUE)
            Toast.makeText(this, "Registration Failed! Email may already exist.", Toast.LENGTH_LONG).show();
        }
    }

    /**
     * This method is called when the "View All Registered Users" button is clicked (from the XML).
     * It starts the next screen (DisplayActivity).
     */
    public void viewUsers(View view) {
        Intent intent = new Intent(this, DisplayActivity.class);
        startActivity(intent);
    }
}
