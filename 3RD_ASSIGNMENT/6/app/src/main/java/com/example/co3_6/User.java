package com.example.co3_6;

/**
 * This is our blueprint for a User.
 * It holds the information (Name, Email, Password) that we save and display.
 */
public class User {
    // These are the pieces of information for every User.
    private int id; // The unique number for the user in the database
    private String name;
    private String email;
    private String password;

    // A special method (constructor) to create a new User object.
    public User(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Special methods (getters) to let other files read the information.
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    // Since we don't need to change the values after creating, we omit "setters".
}
