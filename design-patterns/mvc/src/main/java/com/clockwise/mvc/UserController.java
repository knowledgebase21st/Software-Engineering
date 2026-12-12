package com.clockwise.mvc;

/** Controller: coordinates the Model and the View.
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */
public class UserController {
    private final UserModel model;
    private final UserView view;

    public UserController(UserModel model, UserView view) {
        this.model = model;
        this.view = view;
    }

    /** Updates user information in the Model. */
    public void updateUserDetails(String name, String email) {
        model.setName(name);
        model.setEmail(email);
    }

    /** Gets data from the Model and asks the View to display it. */
    public void displayUserDetails() {
        view.displayUserDetails(model.getName(), model.getEmail());
    }
}
