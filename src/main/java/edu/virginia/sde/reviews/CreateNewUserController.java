package edu.virginia.sde.reviews;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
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
    private CheckBox checkBox;

    @FXML
    private Button createNewUserButton;

    private Stage primaryStage;

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @FXML
    private void handleCreateNewUser() {
        UserService userService = new UserService();
        userService.createNewUser(username, password);
    }

}
