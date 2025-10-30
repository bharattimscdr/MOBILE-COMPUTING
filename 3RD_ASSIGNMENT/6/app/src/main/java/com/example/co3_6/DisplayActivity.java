package com.example.co3_6;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import java.util.List;

/**
 * This activity fetches all users from the SQLite database and displays them in a ListView.
 */
public class DisplayActivity extends AppCompatActivity {

    private ListView listViewUsers;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        // 1. Connect the Java variable to the big list in the XML layout
        listViewUsers = findViewById(R.id.listViewUsers);

        // 2. Initialize our Database Helper
        dbHelper = new DatabaseHelper(this);

        // 3. Load the data when the screen starts
        loadUsersData();
    }

    /**
     * This method asks the Database Helper for all the saved users and then puts them in the list.
     */
    private void loadUsersData() {
        // 1. Get the list of all users from the database
        List<User> userList = dbHelper.getAllUsers();

        // 2. Check if we found any users
        if (userList.isEmpty()) {
            Toast.makeText(this, "No registered users found in the database.", Toast.LENGTH_LONG).show();
            return;
        }

        // 3. Create the Adapter (the tool that fits data into the list)
        // R.layout.list_item_user is the design for one row
        UserAdapter adapter = new UserAdapter(this, R.layout.list_item_user, userList);

        // 4. Connect the adapter to the ListView to display the data
        listViewUsers.setAdapter(adapter);

        // Optional: Show how many users were found
        Toast.makeText(this, userList.size() + " users loaded successfully.", Toast.LENGTH_SHORT).show();
    }
}
