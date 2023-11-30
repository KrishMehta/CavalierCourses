package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CourseSearchController {

    @FXML
    private TableView<Course> table;

    @FXML
    private TableColumn<Course, String> subjectColumn;

    @FXML
    private TableColumn<Course, String> numberColumn;

    @FXML
    private TableColumn<Course, String> titleColumn;

    @FXML
    private TableColumn<Course, Double> ratingColumn;

    @FXML
    private TextField subject;

    @FXML
    private TextField number;

    @FXML
    private TextField title;

    @FXML
    private Button searchButton;

    @FXML
    private Button addCourseButton;

    @FXML
    private Button myReviewsButton;

    @FXML
    private Button logOutButton;

    @FXML
    private void handleLogOutButton(ActionEvent event) {
        SceneUtil.switchScene(event, "login.fxml");
    }

    @FXML
    private void handleMyReviewsButton(ActionEvent event) {
        // TODO: Create my_reviews.fxml
        SceneUtil.switchScene(event, "my_reviews.fxml");
    }

}
