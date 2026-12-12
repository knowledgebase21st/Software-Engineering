package com.clockwise.mvc;

/** View: displays user information.
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */
public class UserView {
    /** Displays the supplied user details. */
    public void displayUserDetails(String name, String email) {
        System.out.println("User Details");
        System.out.println("------------");
        System.out.println("Name : " + name);
        System.out.println("Email: " + email);
    }
}
