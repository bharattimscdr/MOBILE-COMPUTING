// app/src/main/java/.../MainActivity.java
package com.example.c03_11;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "GitHubUserFetch";
    // The API URL provided in the question
    private static final String API_URL = "https://api.github.com/users";

    private RecyclerView recyclerView;
    private UserAdapter userAdapter;
    private final OkHttpClient client = new OkHttpClient();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Setup RecyclerView
        recyclerView = findViewById(R.id.recyclerViewUsers);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize the adapter with an empty list first
        userAdapter = new UserAdapter(new ArrayList<>());
        recyclerView.setAdapter(userAdapter);

        // 2. Start the network operation
        fetchGitHubUsers();
    }

    private void fetchGitHubUsers() {
        // OkHttp requires network operations to be done on a background thread.
        // We use client.newCall(request).enqueue() which does this automatically.

        Request request = new Request.Builder()
                .url(API_URL) // Set the URL to fetch data from
                .build();

        // enqueue is for asynchronous (background) network calls
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                // If the robot fails to talk to the internet!
                Log.e(TAG, "Failed to connect to API", e);
                // Switch to the main thread to update the UI (show a message)
                runOnUiThread(() ->
                        Toast.makeText(MainActivity.this, "Network Error: Check Internet", Toast.LENGTH_LONG).show()
                );
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                // If the robot successfully talked to the internet!
                try (Response currentResponse = response) {
                    if (!currentResponse.isSuccessful()) {
                        // The server sent back an error (e.g., 404, 500)
                        throw new IOException("Unexpected code " + currentResponse);
                    }

                    // Get the secret JSON code as a string
                    final String jsonResponse = currentResponse.body().string();
                    Log.d(TAG, "JSON Response Received: " + jsonResponse.substring(0, Math.min(jsonResponse.length(), 200)) + "...");

                    // --- JSON PARSING using GSON ---
                    // Gson is an easier way to read the JSON code!
                    Gson gson = new Gson();
                    Type userListType = new TypeToken<List<com.tims.co3_11.User>>() {}.getType();
                    // Gson automatically converts the JSON string into a List of User objects!
                    final List<com.tims.co3_11.User> users = gson.fromJson(jsonResponse, userListType);

                    // --- Update UI ---
                    // We must go back to the main thread to update the RecyclerView
                    runOnUiThread(() -> {
                        if (users != null && !users.isEmpty()) {
                            // Give the list of users to the adapter
                            userAdapter.setUsers(users);
                            Toast.makeText(MainActivity.this, "Successfully loaded " + users.size() + " users!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(MainActivity.this, "No users found or empty data.", Toast.LENGTH_LONG).show();
                        }
                    });

                } catch (Exception e) {
                    Log.e(TAG, "Error parsing JSON or I/O failure", e);
                    runOnUiThread(() ->
                            Toast.makeText(MainActivity.this, "Data Processing Error!", Toast.LENGTH_LONG).show()
                    );
                }
            }
        });
    }
}