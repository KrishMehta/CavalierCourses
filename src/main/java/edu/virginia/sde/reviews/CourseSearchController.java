package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.awt.*;

public class CourseSearchController {

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;
    private final UserService userService = new UserService();
//    private void handleLogIn(ActionEvent event) {
//        boolean loggedIn = userService.loginUser(username.getText(), password.getText());
//
//        if (loggedIn) {
//            SceneUtil.switchScene(event, "course_search.fxml");
//        } else {
//            System.out.println("Could not log in. Please try again.");
//        }
//    }


}
