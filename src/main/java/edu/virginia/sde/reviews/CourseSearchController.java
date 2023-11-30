package edu.virginia.sde.reviews;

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
    private MenuBar menuBar;

    @FXML
    private Menu logOutMenu;

    @FXML
    private Menu myReviewsMenu;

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

}
