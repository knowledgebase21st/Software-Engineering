package com.clockwise.mvc;

/** Model: stores user data.
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */
public class UserModel {
    private String name;
    private String email;

    public UserModel(String name, String email) {
        this.name = name;
        this.email = email;
    }

    /** @return the user's name */
    public String getName() { return name; }

    /** @param name the user's new name */
    public void setName(String name) { this.name = name; }

    /** @return the user's email address */
    public String getEmail() { return email; }

    /** @param email the user's new email address */
    public void setEmail(String email) { this.email = email; }
}
