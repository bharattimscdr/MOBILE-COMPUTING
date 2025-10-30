package com.example.co_1_8;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View; // Required for the public onClick method
import android.widget.Button;

// Default imports from your template (Keep these):
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Boilerplate code from your project template (DO NOT TOUCH):
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // The Intent logic is now moved to the public openTimsWebPage method below.
    }

    // This public method is called when the button is clicked (via android:onClick in XML)
    public void openTimsWebPage(View v) {
        // ----------------- IMPLICIT INTENT CODE -----------------

        // A. Define the URL
        String url = "https://www.timscdrmumbai.in/";
        Uri webpage = Uri.parse(url);

        // B. Create the Implicit Intent (ACTION_VIEW + Data)
        Intent implicitIntent = new Intent(Intent.ACTION_VIEW, webpage);

        // C. Safety Check: Always check if an app can handle the intent
        if (implicitIntent.resolveActivity(getPackageManager()) != null) {

            // D. Execute the intent
            startActivity(implicitIntent);
        }
        // ----------------- END OF IMPLICIT INTENT CODE -----------------
    }
}