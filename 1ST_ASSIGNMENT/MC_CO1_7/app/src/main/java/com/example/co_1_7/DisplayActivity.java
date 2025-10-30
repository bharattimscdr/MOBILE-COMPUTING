package com.example.co_1_7;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DisplayActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_display);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Get the Intent that started this activity (the "envelope")
        Intent intent = getIntent();

        // 2. Extract the message using the key defined in MainActivity
        // The key must match exactly: MainActivity.EXTRA_MESSAGE
        String message = intent.getStringExtra(MainActivity.EXTRA_MESSAGE);

        // 3. Find the TextView on the display screen using its ID
        TextView textView = findViewById(R.id.received_message_textview);

        // 4. Set the text of the TextView to the received message
        if (message != null && !message.isEmpty()) {
            textView.setText(message);
        } else {
            // Handle case where no message was sent (optional)
            textView.setText("No message received!");
        }
    }
}