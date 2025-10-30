package com.example.co_1_2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

/**
 * MainActivity handles the logic for the Compose Email UI.
 * * NOTE: The package name 'com.example.emaillayoutpractical'
 * should match the package name you configured when creating the project.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This links the Java class to the XML layout file
        setContentView(R.layout.activity_main);

        // Find the Button element from the XML layout using its ID
        Button sendButton = findViewById(R.id.buttonSend);

        // Set an OnClickListener to define what happens when the button is tapped
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Display a temporary message to the user when the button is pressed.
                // In a real app, this is where you would handle sending the email.
                Toast.makeText(MainActivity.this, "Email Sent (Simulated)!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
