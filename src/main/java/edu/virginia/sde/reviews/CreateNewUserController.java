package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

/**
 * Class created by Krish
 */

public class CreateNewUserController {

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private TextField visiblePassword;

    @FXML
    private CheckBox showPasswordCheckBox;

    // https://www.youtube.com/watch?v=cG9VV8wbOC0
    // Used to switch between visible password and hidden password
    @FXML
    private void handleShowPasswordCheckBox() {
        if (showPasswordCheckBox.isSelected()) {
            visiblePassword.setText(password.getText());
            visiblePassword.setVisible(true);
            password.setVisible(false);
        } else {
            password.setText(visiblePassword.getText());
            password.setVisible(true);
            visiblePassword.setVisible(false);
        }
    }

    @FXML
    private void handleCreateNewUserButton(ActionEvent event) {
        String usernameText = username.getText();
        String passwordText = password.getText();

        // AI Agent: ChatGPT
        // Prompt: How do you display an error in JavaFX?
        if (usernameText.isEmpty()) {
            Alert alert = new Alert(AlertType.ERROR, "Invalid Username",
                    "The username field is empty. Please choose a username.");
            alert.display();
        } else if (isUsernameTaken(usernameText)) {
            Alert alert = new Alert(AlertType.ERROR, "Username Taken",
                    "The username '" + usernameText + "' is taken. Please choose a different username.");
            alert.display();
        } else if (passwordText.length() < 8) {
            Alert alert = new Alert(AlertType.ERROR, "Invalid Password",
                    "The password must be at least 8 characters. Please choose a new password.");
            alert.display();
        } else {
            UserService userService = new UserService();
            userService.createNewUser(username, password);
            Alert alert = new Alert(AlertType.INFORMATION, "User Created",
                    "User successfully created. Please log in.");
            alert.display();
            SceneUtil.switchScene(event, "login.fxml");
        }
    }

    @FXML
    private void handleBackButton(ActionEvent event) {
        SceneUtil.switchScene(event, "login.fxml");
    }

    private boolean isUsernameTaken(String username) {
        UserService userService = new UserService();
        return userService.isUsernameTaken(username);
    }

}
