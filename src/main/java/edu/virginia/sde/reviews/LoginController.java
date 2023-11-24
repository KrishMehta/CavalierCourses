package edu.virginia.sde.reviews;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

/**
 * Class created by Krish
 */

public class LoginController {

    @FXML
    private TextField username;

    @FXML
    private TextField password;

    @FXML
    private Button loginButton;

    @FXML
    private Button createNewUserButton;

    public void initialize() {
        createNewUserButton.setOnAction(event ->
                SceneUtil.switchScene(event, "create_new_user.fxml"));
    }

}
