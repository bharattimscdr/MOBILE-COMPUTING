package com.example.co_1_7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    // IMPORTANT: This public constant is the unique key used to label and retrieve the data.
    // Both activities MUST use this exact string to ensure the data is passed correctly.
    public static final String EXTRA_MESSAGE = "com.example.co_1_7.MESSAGE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Standard boilerplate for layout adjustments (kept from your original setup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Get references to the UI elements using their IDs from activity_main.xml
        EditText messageInput = (EditText) findViewById(R.id.message_input_edittext);
        Button sendButton = (Button) findViewById(R.id.send_data_button);

        // 2. Define the action when the button is clicked
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 3. Get the text input and convert it to a String
                String message = messageInput.getText().toString();

                // 4. Create an Intent, specifying the current Activity (MainActivity.this)
                // and the target Activity (DisplayActivity.class)
                Intent intent = new Intent(MainActivity.this, DisplayActivity.class);

                // 5. Attach the data (message) to the Intent using the unique key
                intent.putExtra(EXTRA_MESSAGE, message);

                // 6. Start the second activity, carrying the Intent (and the data) with it
                startActivity(intent);
            }
        });
    }
}
