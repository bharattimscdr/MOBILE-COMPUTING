package com.example.c03_10;

import androidx.appcompat.app.AppCompatActivity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    // 1. Declare the TextViews from the layout
    private TextView textViewLogin;
    private TextView textViewId;
    // The URL for the GitHub user data we will fetch
    private static final String GITHUB_API_URL = "https://api.github.com/users/octocat";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Link the variables to the UI elements using their IDs
        textViewLogin = findViewById(R.id.textViewLogin);
        textViewId = findViewById(R.id.textViewId);

        // Set initial text
        textViewLogin.setText("Login: (Click Fetch)");
        textViewId.setText("ID: (Click Fetch)");
    }

    // This method is called when the "Fetch User Data" button is clicked (set in XML)
    public void fetchData(View view) {
        // 3. Start the background task to fetch data
        new FetchDataTask().execute(GITHUB_API_URL);
    }

    // ******************************************************************
    // 4. Create an AsyncTask class for background networking
    // Params: URL (String), Progress (Void), Result (String - the JSON)
    private class FetchDataTask extends AsyncTask<String, Void, String> {

        // A. Runs on a background thread (doInBackground)
        @Override
        protected String doInBackground(String... urls) {
            HttpURLConnection urlConnection = null;
            BufferedReader reader = null;
            String jsonResponse = null;

            // Check if a URL was provided
            if (urls.length == 0) {
                return null;
            }

            try {
                // 1. Setup the connection
                URL url = new URL(urls[0]);
                urlConnection = (HttpURLConnection) url.openConnection();
                urlConnection.setRequestMethod("GET"); // We want to GET data
                urlConnection.connect();

                // 2. Read the input stream (the data sent from the server)
                InputStream inputStream = urlConnection.getInputStream();
                if (inputStream == null) {
                    return null; // Nothing to do
                }

                // Read the data line by line
                reader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder buffer = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    buffer.append(line + "\n");
                }

                if (buffer.length() == 0) {
                    return null; // Stream was empty
                }
                jsonResponse = buffer.toString();

            } catch (Exception e) {
                Log.e("MainActivity", "Error fetching data: ", e);
                // Return null on error
                return null;
            } finally {
                // 3. Close the connection and reader
                if (urlConnection != null) {
                    urlConnection.disconnect();
                }
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (final Exception e) {
                        Log.e("MainActivity", "Error closing stream", e);
                    }
                }
            }
            return jsonResponse; // This is the full JSON text
        }

        // B. Runs on the main UI thread after doInBackground finishes (onPostExecute)
        @Override
        protected void onPostExecute(String jsonResult) {
            if (jsonResult != null) {
                // 5. Success! Now parse the JSON data
                parseJsonAndDisplay(jsonResult);
            } else {
                // 6. Handle failure
                Toast.makeText(MainActivity.this, "Failed to fetch data.", Toast.LENGTH_LONG).show();
                textViewLogin.setText("Login: ERROR");
                textViewId.setText("ID: Check Logcat");
            }
        }
    }

    // ******************************************************************
    // 7. Function to parse the JSON string and update the UI
    private void parseJsonAndDisplay(String jsonString) {
        try {
            // 1. Create a main JSON object from the string
            JSONObject githubUser = new JSONObject(jsonString);

            // 2. Extract the specific data fields we want
            // The JSON looks like: {"login": "octocat", "id": 583231, ...}
            String login = githubUser.getString("login");
            int id = githubUser.getInt("id");

            // 3. Update the TextViews on the screen
            textViewLogin.setText("Login: " + login);
            textViewId.setText("ID: " + id);

            Toast.makeText(this, "Data successfully parsed!", Toast.LENGTH_SHORT).show();

        } catch (JSONException e) {
            // Handle errors if the JSON structure is wrong or keys are missing
            Log.e("MainActivity", "JSON parsing error: ", e);
            Toast.makeText(this, "JSON Parsing Error.", Toast.LENGTH_LONG).show();
        }
    }
}