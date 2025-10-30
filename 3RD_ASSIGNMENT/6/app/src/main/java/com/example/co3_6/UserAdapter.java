package com.example.co3_6;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

/**
 * This Adapter takes our list of User objects and makes them look pretty inside the ListView.
 */
public class UserAdapter extends ArrayAdapter<User> {

    private Context mContext;
    private int mResource;

    // Special method to prepare the adapter
    public UserAdapter(@NonNull Context context, int resource, @NonNull List<User> objects) {
        super(context, resource, objects);
        this.mContext = context;
        this.mResource = resource;
    }

    /**
     * This is the most important method. It is called for every single item in the list
     * to draw its layout.
     */
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // 1. Get the current User object
        User user = getItem(position);

        // 2. Prepare the layout inflater (the tool that turns XML into a real View)
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(mContext);
            convertView = inflater.inflate(mResource, parent, false);
        }

        // 3. Find the TextViews from our list_item_user.xml
        TextView tvName = convertView.findViewById(R.id.textViewUserName);
        TextView tvEmail = convertView.findViewById(R.id.textViewUserEmail);

        // 4. Fill the TextViews with the User's data
        if (user != null) {
            tvName.setText("ID: " + user.getId() + " | Name: " + user.getName());
            tvEmail.setText("Email: " + user.getEmail());
        }

        // 5. Give the completed row back to the ListView
        return convertView;
    }
}
