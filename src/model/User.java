// User.java
package model;

// the base class for all users

public abstract class User {

    private String userId;
    private String name;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    // defining the users role
    public abstract String getRole();

    @Override // not used as it was the old concept of asking for the user ID and name
    public String toString() {
        return getRole() + " | ID: " + userId + " | Name: " + name;
    }
}