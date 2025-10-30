package com.example.co3_8;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.ContentResolver;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract; // Essential for Content Provider access
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // A unique code for the permission request
    private static final int PERMISSIONS_REQUEST_READ_CONTACTS = 100;
    private ListView contactsListView;
    private ArrayList<String> contactsList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize the ListView and the list storage
        contactsListView = findViewById(R.id.contacts_list_view);
        contactsList = new ArrayList<>();

        // 2. Start the permission process
        checkAndRequestPermissions();
    }

    // ---------------------- PERMISSION HANDLERS ----------------------

    private void checkAndRequestPermissions() {
        // Check if permission is already granted
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)
                != PackageManager.PERMISSION_GRANTED) {

            // Permission is NOT granted, so we ask the user
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.READ_CONTACTS},
                    PERMISSIONS_REQUEST_READ_CONTACTS);
        } else {
            // Permission IS granted, read the contacts
            readContactsFromContentProvider();
        }
    }

    // This runs after the user makes a choice (Allow/Deny) on the permission dialog
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PERMISSIONS_REQUEST_READ_CONTACTS) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Success! Read the contacts.
                readContactsFromContentProvider();
            } else {
                // Denied! Show a message.
                Toast.makeText(this, "Contacts permission denied. Cannot load list.", Toast.LENGTH_LONG).show();
            }
        }
    }

    // ---------------------- CONTENT PROVIDER LOGIC ----------------------

    private void readContactsFromContentProvider() {
        // ContentResolver is the client object that talks to the Contacts Content Provider
        ContentResolver cr = getContentResolver();

        // 1. URI for the main Contacts table (like the address of the main contact book)
        android.net.Uri uri = ContactsContract.Contacts.CONTENT_URI;

        // The columns we want from the main table
        String[] projection = new String[]{
                ContactsContract.Contacts._ID,
                ContactsContract.Contacts.DISPLAY_NAME,
                ContactsContract.Contacts.HAS_PHONE_NUMBER // Flag to check if details exist
        };

        // First Query: Get the list of all contacts (ID, Name, HasPhoneFlag)
        Cursor cursor = cr.query(
                uri,
                projection,
                null,
                null,
                ContactsContract.Contacts.DISPLAY_NAME + " ASC"
        );

        if (cursor != null && cursor.getCount() > 0) {

            // Loop through all the contacts found in the first query
            while (cursor.moveToNext()) {

                // Get the ID and Name for the current contact
                String contactId = cursor.getString(cursor.getColumnIndex(ContactsContract.Contacts._ID));
                String contactName = cursor.getString(cursor.getColumnIndex(ContactsContract.Contacts.DISPLAY_NAME));
                String hasPhone = cursor.getString(cursor.getColumnIndex(ContactsContract.Contacts.HAS_PHONE_NUMBER));

                String contactInfo = contactName; // Start the display string with the name

                // Check if the contact has a phone number (HAS_PHONE_NUMBER > 0 means YES)
                if (Integer.parseInt(hasPhone) > 0) {

                    // Second Query: Get the phone number using the contact ID
                    Cursor phoneCursor = cr.query(
                            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                            null,
                            // Select numbers where the CONTACT_ID matches the one we just read
                            ContactsContract.CommonDataKinds.Phone.CONTACT_ID + " = ?",
                            new String[]{contactId},
                            null
                    );

                    if (phoneCursor != null) {
                        // A contact can have multiple numbers, so loop through them
                        while (phoneCursor.moveToNext()) {
                            // Get the actual phone number string
                            String phoneNumber = phoneCursor.getString(
                                    phoneCursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER));

                            // Append the number to the name string for display
                            contactInfo += "\n\tPhone: " + phoneNumber;
                        }
                        phoneCursor.close(); // Close the second cursor
                    }
                }

                // Add the formatted string (Name + Phone) to the list
                contactsList.add(contactInfo);
            }

            cursor.close(); // Close the first cursor

            // Connect the data to the ListView using an ArrayAdapter
            adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, // Simple pre-defined layout
                    contactsList);
            contactsListView.setAdapter(adapter);

        } else {
            Toast.makeText(this, "No contacts found or error reading data.", Toast.LENGTH_LONG).show();
        }
    }
}