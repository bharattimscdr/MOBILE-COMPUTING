// MainActivity.java
package com.example.co3_13;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    // 1. Declare variables for the Text Views
    private TextView loginTextView;
    private TextView idTextView;
    private TextView urlTextView;

    // The base URL for the GitHub API
    private static final String BASE_URL = "https://api.github.com/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Connect the Java variables to the XML Text Views using their IDs
        loginTextView = findViewById(R.id.loginTextView);
        idTextView = findViewById(R.id.idTextView);
        urlTextView = findViewById(R.id.urlTextView);
    }

    // 3. This method is called when the button is clicked (from the 'android:onClick' in XML)
    public void fetchData(View view) {
        // Reset the text views
        loginTextView.setText("Login: Fetching...");
        idTextView.setText("ID: Fetching...");
        urlTextView.setText("Avatar URL: Fetching...");

        // 4. Create the Retrofit builder
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL) // Set the main website address
                // Add the converter so Retrofit knows how to turn JSON into our GitHubUser object
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        // 5. Create an implementation of the GitHubService interface
        GitHubService service = retrofit.create(GitHubService.class);

        // 6. Define the specific API call. We'll fetch the data for the 'google' user.
        Call<GitHubUser> call = service.getUserDetails("google");

        // 7. Make the network request asynchronously (in the background)
        call.enqueue(new Callback<GitHubUser>() {
            // This runs if the network request is successful (Code 200)
            @Override
            public void onResponse(Call<GitHubUser> call, Response<GitHubUser> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // The JSON has been successfully converted into a GitHubUser object
                    GitHubUser user = response.body();

                    // 8. Update the Text Views with the data we got
                    loginTextView.setText("Login: " + user.getLogin());
                    idTextView.setText("ID: " + user.getId());
                    urlTextView.setText("Avatar URL: " + user.getAvatarUrl());

                    Toast.makeText(MainActivity.this, "Data Parsed Successfully!", Toast.LENGTH_SHORT).show();

                } else {
                    // The server responded, but maybe with an error code (e.g., 404 Not Found)
                    loginTextView.setText("Login: ERROR");
                    idTextView.setText("ID: ERROR");
                    urlTextView.setText("Avatar URL: ERROR");
                    Toast.makeText(MainActivity.this, "Response NOT successful: " + response.code(), Toast.LENGTH_LONG).show();
                }
            }

            // This runs if the network request failed (e.g., no internet, connection problem)
            @Override
            public void onFailure(Call<GitHubUser> call, Throwable t) {
                loginTextView.setText("Login: FAILED");
                idTextView.setText("ID: FAILED");
                urlTextView.setText("Avatar URL: FAILED");
                Toast.makeText(MainActivity.this, "Network FAILED: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}