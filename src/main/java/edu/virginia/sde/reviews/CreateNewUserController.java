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
        String enteredPassword = password.getText();

        if (enteredPassword.length() < 8) {
            // ChatGPT: how would I create an error message for this if the password has a length of less than 8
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
