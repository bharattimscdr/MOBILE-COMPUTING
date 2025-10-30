// app/src/main/java/.../UserAdapter.java
package com.example.c03_11;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private final List<com.tims.co3_11.User> userList;

    // Constructor to get the list of users
    public UserAdapter(List<com.tims.co3_11.User> userList) {
        this.userList = userList;
    }

    // 1. This function creates the visual box for each user
    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    // 2. This function puts the correct user's data into the box
    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        com.tims.co3_11.User user = userList.get(position);
        holder.textViewLogin.setText(user.getLogin());
        holder.textViewId.setText("ID: " + user.getId());
        holder.textViewUrl.setText("URL: " + user.getUrl());
    }

    // 3. This tells the list how many users we have
    @Override
    public int getItemCount() {
        return userList.size();
    }

    // Helper function to update the list of users after we fetch them
    public void setUsers(List<com.tims.co3_11.User> newUsers) {
        userList.clear(); // Empty the old list
        userList.addAll(newUsers); // Add the new users
        notifyDataSetChanged(); // Tell the RecyclerView to redraw itself
    }


    // This class finds the TextViews inside the item_user.xml
    public static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView textViewLogin;
        TextView textViewId;
        TextView textViewUrl;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewLogin = itemView.findViewById(R.id.textViewLogin);
            textViewId = itemView.findViewById(R.id.textViewId);
            textViewUrl = itemView.findViewById(R.id.textViewUrl);
        }
    }
}