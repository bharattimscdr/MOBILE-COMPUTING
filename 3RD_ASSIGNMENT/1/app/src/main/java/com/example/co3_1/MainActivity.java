package com.example.co3_1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    // 1. Define the constant file name for internal storage
    private static final String FILE_NAME = "my_internal_file.txt";

    // 2. Declare UI elements
    private EditText editTextData;
    private TextView textViewLoadedData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 3. Initialize UI elements by connecting them to the layout IDs
        editTextData = findViewById(R.id.editTextData);
        textViewLoadedData = findViewById(R.id.textViewLoadedData);
    }

    // 4. Method to save data to internal storage (called by buttonSave)
    public void saveData(View view) {
        String data = editTextData.getText().toString();
        FileOutputStream fos = null;

        try {
            // openFileOutput() creates or opens the file in internal storage
            // MODE_PRIVATE means only this application can access the file
            fos = openFileOutput(FILE_NAME, MODE_PRIVATE);
            fos.write(data.getBytes());

            editTextData.setText(""); // Clear input after saving
            Toast.makeText(this, "Data Saved Successfully!",
                    Toast.LENGTH_LONG).show();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error: File Not Found!", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error: I/O Exception!", Toast.LENGTH_SHORT).show();
        } finally {
            if (fos != null) {
                try {
                    fos.close(); // Close the stream
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // 5. Method to load data from internal storage (called by buttonLoad)
    public void loadData(View view) {
        FileInputStream fis = null;

        try {
            // openFileInput() opens the file for reading
            fis = openFileInput(FILE_NAME);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String text;

            // Read the file content line by line
            while ((text = br.readLine()) != null) {
                sb.append(text).append("\n");
            }

            // Display the loaded content
            textViewLoadedData.setText(sb.toString());
            Toast.makeText(this, "Data Loaded!", Toast.LENGTH_SHORT).show();

        } catch (FileNotFoundException e) {
            // Handle the case where the file hasn't been saved yet
            textViewLoadedData.setText("File '" + FILE_NAME + "' not found! Please save data first.");
            Toast.makeText(this, "File not found! Save data first.", Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error loading file!", Toast.LENGTH_SHORT).show();
        } finally {
            if (fis != null) {
                try {
                    fis.close(); // Close the stream
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}