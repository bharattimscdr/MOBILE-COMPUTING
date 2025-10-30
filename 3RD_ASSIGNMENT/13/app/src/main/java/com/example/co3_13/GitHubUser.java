// GitHubUser.java
package com.example.co3_13;

import com.google.gson.annotations.SerializedName;

public class GitHubUser {
    // This is how the field is named in the JSON: "login"
    private String login;

    // This is how the field is named in the JSON: "id"
    private int id;

    // This tells GSON that the Java variable 'avatarUrl' corresponds to the JSON field 'avatar_url'
    @SerializedName("avatar_url")
    private String avatarUrl;

    // You need "Getter" methods so we can read the data later
    public String getLogin() {
        return login;
    }

    public int getId() {
        return id;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }
}