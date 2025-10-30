package com.example.co3_7; // **MAKE SURE THIS PACKAGE NAME MATCHES YOURS**

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.co3_7.DBHelper;
import com.example.co3_7.R;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    // 1. Declare UI Elements and DBHelper
    EditText editName, editCourse, editId;
    Button buttonAdd, buttonView, buttonUpdate, buttonDelete;
    TextView textResult;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Initialize UI Elements
        editName = findViewById(R.id.edit_name);
        editCourse = findViewById(R.id.edit_course);
        editId = findViewById(R.id.edit_id);
        textResult = findViewById(R.id.text_result);

        buttonAdd = findViewById(R.id.button_add);
        buttonView = findViewById(R.id.button_view);
        buttonUpdate = findViewById(R.id.button_update);
        buttonDelete = findViewById(R.id.button_delete);

        // 3. Set Click Listeners
        buttonAdd.setOnClickListener(this);
        buttonView.setOnClickListener(this);
        buttonUpdate.setOnClickListener(this);
        buttonDelete.setOnClickListener(this);

        // 4. Initialize DBHelper
        dbHelper = new DBHelper(this);
    }

    // 5. Handle Button Clicks
    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.button_add) {
            insertRecord(); // Create (Insert)
        } else if (id == R.id.button_view) {
            viewRecords(); // Read
        } else if (id == R.id.button_update) {
            updateRecord(); // Update
        } else if (id == R.id.button_delete) {
            deleteRecord(); // Delete
        }
    }

    // =========================================================================
    // C R U D Methods
    // =========================================================================

    // C - Create (Insert a new record)
    private void insertRecord() {
        String name = editName.getText().toString().trim();
        String course = editCourse.getText().toString().trim();

        if (name.isEmpty() || course.isEmpty()) {
            Toast.makeText(this, "Name and Course are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 1. Get a writable database (like opening the notebook to write)
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // 2. Create a map of values (ContentValues is like a table row)
        ContentValues values = new ContentValues();
        values.put(DBHelper.COL_NAME, name);
        values.put(DBHelper.COL_COURSE, course);

        // 3. Insert the new row, returns the new row ID
        long newRowId = db.insert(DBHelper.TABLE_NAME, null, values);

        if (newRowId != -1) {
            Toast.makeText(this, "Record Added! ID: " + newRowId, Toast.LENGTH_LONG).show();
            // Clear inputs after successful insert
            editName.setText("");
            editCourse.setText("");
            viewRecords(); // Refresh the view
        } else {
            Toast.makeText(this, "Error inserting record.", Toast.LENGTH_SHORT).show();
        }
        db.close();
    }

    // R - Read (Retrieve all records)
    private void viewRecords() {
        // 1. Get a readable database (like opening the notebook to read)
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // 2. Define the columns we want to retrieve
        String[] projection = {
                DBHelper.COL_ID,
                DBHelper.COL_NAME,
                DBHelper.COL_COURSE
        };

        // 3. Query the database, Cursor is like a pointer to the result set
        Cursor cursor = db.query(
                DBHelper.TABLE_NAME,
                projection,
                null, // selection (WHERE clause)
                null, // selection arguments
                null, // group by
                null, // having
                DBHelper.COL_ID + " ASC" // sort order
        );

        StringBuilder data = new StringBuilder("ID | NAME | COURSE\n-------------------\n");

        // 4. Loop through all the results
        while (cursor.moveToNext()) {
            long itemId = cursor.getLong(cursor.getColumnIndexOrThrow(DBHelper.COL_ID));
            String itemName = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COL_NAME));
            String itemCourse = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COL_COURSE));

            data.append(itemId).append(" | ")
                    .append(itemName).append(" | ")
                    .append(itemCourse).append("\n");
        }
        cursor.close(); // Always close the cursor!
        db.close();

        // 5. Display the results
        textResult.setText(data.toString());
        Toast.makeText(this, "Records Read!", Toast.LENGTH_SHORT).show();
    }

    // U - Update (Modify an existing record)
    private void updateRecord() {
        String idStr = editId.getText().toString().trim();
        String name = editName.getText().toString().trim();
        String course = editCourse.getText().toString().trim();

        if (idStr.isEmpty()) {
            Toast.makeText(this, "ID is required for Update!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 1. Get a writable database
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // 2. New values for the row
        ContentValues values = new ContentValues();
        if (!name.isEmpty()) values.put(DBHelper.COL_NAME, name);
        if (!course.isEmpty()) values.put(DBHelper.COL_COURSE, course);

        if (values.size() == 0) {
            Toast.makeText(this, "Enter Name or Course to update!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 3. Define 'where' part of query (Which row to update)
        String selection = DBHelper.COL_ID + " LIKE ?";
        String[] selectionArgs = { idStr };

        // 4. Execute the update, returns the number of rows affected
        int count = db.update(
                DBHelper.TABLE_NAME,
                values,
                selection,
                selectionArgs);

        if (count > 0) {
            Toast.makeText(this, count + " Record(s) Updated!", Toast.LENGTH_LONG).show();
            viewRecords(); // Refresh the view
        } else {
            Toast.makeText(this, "No Record found with ID: " + idStr + " to update.", Toast.LENGTH_LONG).show();
        }
        db.close();
    }

    // D - Delete (Remove a record)
    private void deleteRecord() {
        String idStr = editId.getText().toString().trim();

        if (idStr.isEmpty()) {
            Toast.makeText(this, "ID is required for Delete!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 1. Get a writable database
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // 2. Define 'where' part of query
        String selection = DBHelper.COL_ID + " LIKE ?";
        String[] selectionArgs = { idStr };

        // 3. Execute the delete, returns the number of rows deleted
        int deletedRows = db.delete(DBHelper.TABLE_NAME, selection, selectionArgs);

        if (deletedRows > 0) {
            Toast.makeText(this, deletedRows + " Record(s) Deleted! ID: " + idStr, Toast.LENGTH_LONG).show();
            viewRecords(); // Refresh the view
        } else {
            Toast.makeText(this, "No Record found with ID: " + idStr + " to delete.", Toast.LENGTH_LONG).show();
        }
        db.close();
        editId.setText(""); // Clear ID after delete attempt
    }
}