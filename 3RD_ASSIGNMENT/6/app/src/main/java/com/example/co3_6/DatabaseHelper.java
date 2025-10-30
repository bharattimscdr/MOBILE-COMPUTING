package com.example.co3_6;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

/**
 * This class manages our database. It handles creating the tables,
 * saving new users, and fetching all the saved users.
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    // 1. Database Information
    private static final String DATABASE_NAME = "RegistrationDB";
    private static final int DATABASE_VERSION = 1;

    // 2. Table and Column Names
    private static final String TABLE_USERS = "users";
    private static final String KEY_ID = "id";
    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";

    // This special method is called when we create the helper for the first time.
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    /**
     * This method is called ONLY when the database file is created (the very first time).
     * We use it to create our table structure.
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_NAME + " TEXT,"
                + KEY_EMAIL + " TEXT UNIQUE," // UNIQUE means no two users can have the same email
                + KEY_PASSWORD + " TEXT" + ")";
        db.execSQL(CREATE_USERS_TABLE);
        Log.d("DB_LOG", "User table created.");
    }

    /**
     * This method is called if we ever decide to change the database version number (DATABASE_VERSION).
     * It helps us upgrade the table without losing old data.
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older table if it existed
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        // Create tables again
        onCreate(db);
    }

    // --- CRUD Operations (Create, Read, Update, Delete) ---

    /**
     * Inserts a new user into the database.
     * @param user The User object containing name, email, and password.
     * @return true if insertion was successful, false otherwise.
     */
    public boolean addUser(User user) {
        // Get the database ready for writing
        SQLiteDatabase db = this.getWritableDatabase();

        // ContentValues is like a little shopping cart to hold the values we want to save
        ContentValues values = new ContentValues();
        values.put(KEY_NAME, user.getName());       // Put Name into the cart
        values.put(KEY_EMAIL, user.getEmail());     // Put Email into the cart
        values.put(KEY_PASSWORD, user.getPassword()); // Put Password into the cart

        // Insert the shopping cart contents into the 'users' table
        long result = db.insert(TABLE_USERS, null, values);

        // Close the database connection
        db.close();

        // If 'result' is -1, an error occurred (like trying to insert a duplicate email)
        return result != -1;
    }

    /**
     * Fetches all the users saved in the database.
     * @return A list of User objects.
     */
    public List<User> getAllUsers() {
        List<User> userList = new ArrayList<>();
        // Select all query
        String selectQuery = "SELECT * FROM " + TABLE_USERS + " ORDER BY " + KEY_ID + " DESC";

        // Get the database ready for reading
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        // Looping through all rows and adding to list
        if (cursor.moveToFirst()) {
            do {
                // Read the data from the database row by row
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME));
                String email = cursor.getString(cursor.getColumnIndexOrThrow(KEY_EMAIL));
                String password = cursor.getString(cursor.getColumnIndexOrThrow(KEY_PASSWORD));

                // Create a new User object from the retrieved data
                User user = new User(id, name, email, password);
                // Add the user to our list
                userList.add(user);
            } while (cursor.moveToNext());
        }

        // Close the cursor and database connection
        cursor.close();
        db.close();

        return userList;
    }
}
