package com.example.co_1_11; // IMPORTANT: Make sure this matches your package name!

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.Switch;
import android.widget.Toast;

// This is the main screen of our application
public class MainActivity extends AppCompatActivity {

    // This runs when the app screen is first created
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This tells the activity to use the layout we designed in activity_main.xml
        setContentView(R.layout.activity_main);
    }

    /**
     * This is the special function that runs when any of our controls are clicked.
     * We linked all the controls in the XML to call this function (android:onClick="onControlClick").
     * @param view The specific control (Button, CheckBox, etc.) that was clicked.
     */
    public void onControlClick(View view) {
        // Find out the ID of the control that was clicked
        int id = view.getId();
        String message = "";
        String type = "";

        // Check which control it was and set a helpful message
        if (id == R.id.standard_button) {
            type = "Button (Rectangle)";
        } else if (id == R.id.shaped_button) {
            type = "Button (Rounded Pill)";
        } else if (id == R.id.checkbox_control) {
            type = "Checkbox (Square)";
            // Check if the box is now checked or unchecked
            CheckBox cb = (CheckBox) view;
            message = cb.isChecked() ? " is now CHECKED!" : " is now UNCHECKED!";
        } else if (id == R.id.switch_control) {
            type = "Switch (Slider)";
            // Check if the switch is ON or OFF
            Switch sw = (Switch) view;
            message = sw.isChecked() ? " is now ON!" : " is now OFF!";
        } else if (id == R.id.radio_option_a || id == R.id.radio_option_b) {
            type = "Radio Button (Circle)";
            RadioButton rb = (RadioButton) view;
            message = " selected: " + rb.getText();
        } else {
            type = "Unknown Control";
        }

        // Show a little pop-up message (Toast) at the bottom of the screen
        Toast.makeText(this, "Control Clicked: " + type + message, Toast.LENGTH_SHORT).show();
    }
}
