package com.clockwise.mvc;

/** Application entry point demonstrating the MVC pattern.
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */
public class MVCDemo {
    public static void main(String[] args) {
        // Create Model and View objects.
        UserModel model = new UserModel("Alice", "alice@example.com");
        UserView view = new UserView();

        // Controller coordinates the Model and View.
        UserController controller = new UserController(model, view);

        // Display initial data.
        controller.displayUserDetails();

        System.out.println();

        // Update data through the Controller, then display it again.
        controller.updateUserDetails("Bob", "bob@example.com");
        controller.displayUserDetails();
    }
}
