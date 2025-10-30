package com.example.co_1_6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Declare variables to represent the UI elements from the XML layout
    private RadioGroup colorRadioGroup;
    private CheckBox checkSprinkles, checkNuts, checkCherry;
    private Button btnSubmit;
    private TextView resultTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This links the Java code to the XML layout (activity_main.xml)
        setContentView(R.layout.activity_main);

        // 2. Initialize (Find) the UI elements by their unique IDs
        colorRadioGroup = findViewById(R.id.colorRadioGroup);
        checkSprinkles = findViewById(R.id.checkSprinkles);
        checkNuts = findViewById(R.id.checkNuts);
        checkCherry = findViewById(R.id.checkCherry);
        btnSubmit = findViewById(R.id.btnSubmit);
        resultTextView = findViewById(R.id.resultTextView);

        // 3. Set up the Listener for the main button
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // When the button is clicked, execute the logic to display the selection
                displaySelection();
            }
        });
    }

    // 4. This method processes the Radio Buttons and Checkboxes
    private void displaySelection() {
        // --- PART A: Radio Button Logic (Base Color) ---
        // RadioGroup only allows one selection, so we get the ID of the checked button
        int selectedId = colorRadioGroup.getCheckedRadioButtonId();
        String selectedBaseColor = "None Selected";

        if (selectedId != -1) {
            // Find the actual RadioButton object using the ID
            RadioButton selectedRadioButton = findViewById(selectedId);
            selectedBaseColor = selectedRadioButton.getText().toString();
        }

        // --- PART B: Checkbox Logic (Toppings) ---
        // We use a StringBuilder to collect all checked toppings
        StringBuilder toppings = new StringBuilder();

        if (checkSprinkles.isChecked()) {
            toppings.append(checkSprinkles.getText().toString()).append(", ");
        }

        if (checkNuts.isChecked()) {
            toppings.append(checkNuts.getText().toString()).append(", ");
        }

        if (checkCherry.isChecked()) {
            toppings.append(checkCherry.getText().toString()).append(", ");
        }

        // 4e. Clean up the toppings string
        String finalToppings;
        if (toppings.length() > 0) {
            // Remove the trailing comma and space (e.g., "Sprinkles, Nuts, ")
            finalToppings = toppings.substring(0, toppings.length() - 2);
        } else {
            finalToppings = "No extra toppings.";
        }

        // --- PART C: Display the final result ---
        String finalResult = "✨ Your Order is Ready! ✨\n\n"
                + "Base Color: " + selectedBaseColor + "\n"
                + "Toppings: " + finalToppings;

        // Set the final message in the TextView on the screen
        resultTextView.setText(finalResult);
    }
}
