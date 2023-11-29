package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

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
        UserService userService = new UserService();
        boolean loggedIn = userService.loginUser(username.getText(), password.getText());

        if (loggedIn) {
            SceneUtil.switchScene(event, "course_search.fxml");
        }
    }

    @FXML
    private void handleCreateNewUserButton(ActionEvent event) {
        SceneUtil.switchScene(event, "create_new_user.fxml");
    }

}
