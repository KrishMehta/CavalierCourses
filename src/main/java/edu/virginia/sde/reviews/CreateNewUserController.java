package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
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
    private Button closeButton;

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
        if (showPasswordCheckBox.isSelected()) {
            password.setText(visiblePassword.getText());
        }
        UserService userService = new UserService();
        User user = userService.createNewUser(username.getText().trim(), password.getText());
        if (user != null) {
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

    // https://stackoverflow.com/questions/25037724/how-to-close-a-java-window-with-a-button-click-javafx-project
    // How to close the application with a button
    @FXML
    private void handleCloseButton() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }

}