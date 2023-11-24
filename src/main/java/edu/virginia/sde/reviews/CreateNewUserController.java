package edu.virginia.sde.reviews;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

/**
 * Class created by Krish
 */

public class CreateNewUserController {

    @FXML
    private TextField username;

    @FXML
    private TextField password;

    @FXML
    private Button createNewUserButton;

    @FXML
    private void handleCreateNewUser() {
        UserService userService = new UserService();
        userService.createNewUser(username, password);
    }

}
