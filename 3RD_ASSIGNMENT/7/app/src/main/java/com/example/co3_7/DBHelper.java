package com.example.co3_7; // **MAKE SURE THIS PACKAGE NAME MATCHES YOURS**

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DBHelper extends SQLiteOpenHelper {

    // 1. Database and Table Constants
    private static final String DATABASE_NAME = "StudentDB.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_NAME = "students";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_COURSE = "course";

    // SQL statement to create the table
    // It says: "CREATE TABLE students (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, course TEXT)"
    private static final String SQL_CREATE_ENTRIES =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    COL_NAME + " TEXT," +
                    COL_COURSE + " TEXT)";

    // SQL statement to delete the table
    private static final String SQL_DELETE_ENTRIES =
            "DROP TABLE IF EXISTS " + TABLE_NAME;

    // 2. Constructor
    public DBHelper(Context context) {
        // The super constructor calls the necessary parts to create the database file
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // 3. onCreate (Called when the database is created for the first time)
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Run the CREATE TABLE command
        db.execSQL(SQL_CREATE_ENTRIES);
        Log.d("DBHelper", "Database table created.");
    }

    // 4. onUpgrade (Called when DATABASE_VERSION is increased)
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // The simplest upgrade strategy is to just drop the old table and recreate.
        db.execSQL(SQL_DELETE_ENTRIES);
        onCreate(db);
        Log.d("DBHelper", "Database upgraded: Dropped old table and recreated.");
    }
}