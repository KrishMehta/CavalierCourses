package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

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

    @FXML
    private Button createNewUserButton;

    @FXML
    private Button backButton;

    @FXML
    private void handleCreateNewUser(ActionEvent event) {
            String enteredUsername = username.getText();
        String enteredPassword = password.getText();

        if (enteredUsername.isEmpty()) {
            //ChatGPT: help me create an error message using JavaFX for this issue
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Username cannot be empty");
            alert.setContentText("Please choose a different username.");
            alert.showAndWait();
        } else if (isUsernameTaken(enteredUsername)) {
            //ChatGPT: help me create an error message using JavaFX for this issue
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Username Already Taken");
            alert.setContentText("The username '" + enteredUsername + "' is already taken. Please choose a different username.");
            alert.showAndWait();
        } else if (enteredPassword.length() < 8) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Invalid Password");
            alert.setContentText("Password must be at least 8 characters long. Please enter a new password.");
            alert.showAndWait();
        } else {
            UserService userService = new UserService();
            userService.createNewUser(username, password);

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setTitle("Success");
            successAlert.setHeaderText("Account Created");
            successAlert.setContentText("Account was successfully created. Please log in.");
            successAlert.showAndWait();

            SceneUtil.switchScene(event, "login.fxml");
        }
    }

    private boolean isUsernameTaken(String username) {
        UserService userService = new UserService();
        return userService.isUsernameTaken(username);
    }


    @FXML
    private void handleBackButton(ActionEvent event) {
        SceneUtil.switchScene(event, "login.fxml");
    }

    // https://www.youtube.com/watch?v=cG9VV8wbOC0
    // Used to make switch between visible password and hidden password
    @FXML
    private void handleShowPassword(ActionEvent event) {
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

}
