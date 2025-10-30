package com.example.co3_12;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    // 1. Declare the UI elements (Button and TextView)
    private Button fetchDataButton;
    private TextView dataTextView;

    // 2. The URL we will fetch the JSON data from
    private static final String API_URL = "https://api.github.com/users/mojombo";

    // 3. Volley's RequestQueue: manages network requests
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 4. Connect the variables to the actual elements in activity_main.xml
        fetchDataButton = findViewById(R.id.fetchDataButton);
        dataTextView = findViewById(R.id.dataTextView);

        // 5. Initialize the RequestQueue
        // Application context is used to ensure the queue lasts as long as the app
        requestQueue = Volley.newRequestQueue(this);

        // 6. Set a listener for the button click
        fetchDataButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // When the button is clicked, start the data fetching process
                fetchAndParseJsonData();
            }
        });
    }

    /**
     * This function uses Volley to fetch JSON data from the API_URL
     * and then parses the JSON object to display specific fields.
     */
    private void fetchAndParseJsonData() {
        // Clear the TextView first
        dataTextView.setText("Fetching data... please wait.");

        // Create a new JsonObjectRequest (GET is the default method)
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.GET, // We want to GET data
                API_URL,            // The address to get data from
                null,               // No POST body needed for a GET request
                new Response.Listener<JSONObject>() {
                    // 7. Success Listener: This runs when the data is successfully fetched
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            // 8. JSON Data Parsing (Reading the specific fields)
                            // The fetched data is a JSONObject. We read values using getString/getInt

                            // Extract "login" (username)
                            String login = response.getString("login");

                            // Extract "id"
                            int id = response.getInt("id");

                            // Extract "html_url"
                            String htmlUrl = response.getString("html_url");

                            // Extract "followers"
                            int followers = response.getInt("followers");

                            // 9. Format the output string
                            String result = "✅ Data Parsed Successfully:\n\n" +
                                    "Username (login): " + login + "\n" +
                                    "User ID (id): " + id + "\n" +
                                    "Followers: " + followers + "\n" +
                                    "Profile URL: " + htmlUrl;

                            // 10. Display the formatted data in the TextView
                            dataTextView.setText(result);

                        } catch (JSONException e) {
                            // If we can't find a field (like "login") or the JSON is broken
                            dataTextView.setText("Parsing Error: Could not read JSON fields.");
                            Log.e("Volley_Parse", "JSON Parsing error: " + e.getMessage());
                            Toast.makeText(MainActivity.this, "Error parsing JSON", Toast.LENGTH_LONG).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    // 11. Error Listener: This runs if something went wrong (e.g., no internet, wrong URL)
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        String errorMessage = "Network Error: Could not fetch data.";
                        if (error.getMessage() != null) {
                            errorMessage += "\nDetails: " + error.getMessage();
                        }
                        dataTextView.setText(errorMessage);
                        Log.e("Volley_Error", "Volley Error: " + error.toString());
                        Toast.makeText(MainActivity.this, "Network error. Check internet connection.", Toast.LENGTH_LONG).show();
                    }
                }
        );

        // 12. Add the request to the RequestQueue to execute it
        requestQueue.add(jsonObjectRequest);
    }
}