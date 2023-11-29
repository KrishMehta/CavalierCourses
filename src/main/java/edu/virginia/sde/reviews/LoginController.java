package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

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
    private Button loginButton;

    @FXML
    private Button createNewUserButton;

    private Stage primaryStage;

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @FXML
    private void initialize() {
        createNewUserButton.setOnAction(this::handleCreateNewUser);
    }

    private void handleCreateNewUser(ActionEvent event) {
        SceneUtil.switchScene(event, "create_new_user.fxml");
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


    @FXML
    private void handleLogIn(ActionEvent event) {
        UserService userService = new UserService();
        boolean loggedIn = userService.loginUser(username.getText(), password.getText());

        if (loggedIn) {
            SceneUtil.switchScene(event, "course_search.fxml");
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Incorrect Username or Password");
            alert.setContentText("Please try again.");
            alert.showAndWait();
        }
    }


}
