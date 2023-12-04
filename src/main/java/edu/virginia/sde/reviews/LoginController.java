package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Class created by Krish
 */

public class LoginController {

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private TextField visiblePassword;

    @FXML
    private CheckBox showPasswordCheckBox;

    @FXML
    private Button closeButton;

    private static int userID;

    public static int getUserID() {
        return userID;
    }

    // https://www.youtube.com/watch?v=cG9VV8wbOC0
    // Used to switch between visible password and hidden password
    @FXML
    private void handleShowPassword() {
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
    private void handleLogInButton(ActionEvent event) {
        if (showPasswordCheckBox.isSelected()) {
            password.setText(visiblePassword.getText());
        }
        UserService userService = new UserService();
        User user = userService.logInUser(username.getText().trim(), password.getText());
        if (user != null) {
            userID = user.getId();
            SceneUtil.switchScene(event, "course_search.fxml");
        } else {
            Alert alert = new Alert(AlertType.ERROR, "Invalid Credentials",
                    "The username or password entered is incorrect.");
            alert.display();
        }
    }

    @FXML
    private void handleCreateNewUserButton(ActionEvent event) {
        SceneUtil.switchScene(event, "create_new_user.fxml");
    }

    // https://stackoverflow.com/questions/25037724/how-to-close-a-java-window-with-a-button-click-javafx-project
    // How to close the application with a button
    @FXML
    private void handleCloseButton() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }

}