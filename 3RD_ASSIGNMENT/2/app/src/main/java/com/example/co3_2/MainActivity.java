// file: app/src/main/java/com/timscdr/co3_2/MainActivity.java

package com.example.co3_2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    private static final int STORAGE_PERMISSION_CODE = 101;
    private static final String FILE_NAME = "my_external_data.txt";

    // UI Components
    private EditText editTextContent;
    private TextView textViewReadContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Get references to the UI elements
        editTextContent = findViewById(R.id.editTextContent);
        textViewReadContent = findViewById(R.id.textViewReadContent);

        // 2. Request runtime permissions (required for API 23+)
        // We only request WRITE_EXTERNAL_STORAGE because it implicitly covers READ_EXTERNAL_STORAGE.
        checkPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE, STORAGE_PERMISSION_CODE);
    }

    // =========================================================================
    // SECTION A: PERMISSION CHECKING
    // =========================================================================

    // Method to check if we have the necessary permission
    public void checkPermission(String permission, int requestCode) {
        if (ContextCompat.checkSelfPermission(MainActivity.this, permission)
                == PackageManager.PERMISSION_DENIED) {
            // Requesting the permission
            ActivityCompat.requestPermissions(MainActivity.this,
                    new String[] { permission },
                    requestCode);
        } else {
            Toast.makeText(MainActivity.this, "Storage Permission Already Granted", Toast.LENGTH_SHORT).show();
        }
    }

    // This method is called after the user responds to the permission request
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == STORAGE_PERMISSION_CODE) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(MainActivity.this, "Storage Permission Granted!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "Storage Permission Denied!", Toast.LENGTH_LONG).show();
            }
        }
    }


    // =========================================================================
    // SECTION B: EXTERNAL STORAGE UTILITIES
    // =========================================================================

    // Utility method to check if the external storage is available for writing
    public boolean isExternalStorageWritable() {
        String state = Environment.getExternalStorageState();
        return Environment.MEDIA_MOUNTED.equals(state);
    }

    // Utility method to check if the external storage is available for reading
    public boolean isExternalStorageReadable() {
        String state = Environment.getExternalStorageState();
        return Environment.MEDIA_MOUNTED.equals(state) ||
                Environment.MEDIA_MOUNTED_READ_ONLY.equals(state);
    }

    // Get the directory where we will save our file
    private File getAppSpecificExternalFile() {
        // We use getExternalFilesDir() which creates a directory specific to your app
        // This is the primary external storage.
        File appDir = getExternalFilesDir(null);
        return new File(appDir, FILE_NAME);
    }

    // =========================================================================
    // SECTION C: BUTTON HANDLERS (SAVE and READ)
    // =========================================================================

    /**
     * Called when the 'Save' button is clicked (from activity_main.xml)
     */
    public void saveFile(View view) {
        if (!isExternalStorageWritable()) {
            Toast.makeText(this, "External Storage not writable.", Toast.LENGTH_LONG).show();
            return;
        }

        String content = editTextContent.getText().toString();
        if (content.isEmpty()) {
            Toast.makeText(this, "Please enter some content to save.", Toast.LENGTH_SHORT).show();
            return;
        }

        File file = getAppSpecificExternalFile();
        FileOutputStream fos = null;
        try {
            // Open an output stream to the file. 'true' means append,
            // but we'll overwrite it here.
            fos = new FileOutputStream(file);
            fos.write(content.getBytes(StandardCharsets.UTF_8));
            Toast.makeText(this, "Saved to: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
            editTextContent.setText(""); // Clear the input field

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Save FAILED: " + e.getMessage(), Toast.LENGTH_LONG).show();
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Called when the 'Read' button is clicked (from activity_main.xml)
     */
    public void readFile(View view) {
        if (!isExternalStorageReadable()) {
            Toast.makeText(this, "External Storage not readable.", Toast.LENGTH_LONG).show();
            return;
        }

        File file = getAppSpecificExternalFile();
        if (!file.exists()) {
            textViewReadContent.setText("File not found: " + file.getAbsolutePath());
            Toast.makeText(this, "File not found! Save content first.", Toast.LENGTH_LONG).show();
            return;
        }

        FileInputStream fis = null;
        try {
            fis = new FileInputStream(file);
            InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
            BufferedReader br = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String text;

            // Read line by line
            while ((text = br.readLine()) != null) {
                sb.append(text).append("\n");
            }

            textViewReadContent.setText(sb.toString());
            Toast.makeText(this, "File read successfully!", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
            textViewReadContent.setText("Error reading file: " + e.getMessage());
            Toast.makeText(this, "Read FAILED: " + e.getMessage(), Toast.LENGTH_LONG).show();
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}