// app/src/main/java/.../User.java
package com.tims.co3_11;

import com.google.gson.annotations.SerializedName;

public class User {
    // @SerializedName tells Gson what to look for in the JSON response

    @SerializedName("login")
    private String login;

    @SerializedName("id")
    private int id;

    @SerializedName("url")
    private String url;

    // We need an empty constructor for Gson to work
    public User() {
    }

    // Getter methods to get the data out of the User object
    public String getLogin() {
        return login;
    }

    public int getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }
}