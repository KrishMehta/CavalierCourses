package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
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
    private TextField password;

    @FXML
    private CheckBox checkBox;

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


}
