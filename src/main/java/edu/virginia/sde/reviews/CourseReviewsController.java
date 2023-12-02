package edu.virginia.sde.reviews;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.List;

public class CourseReviewsController {

    @FXML
    private Text course;

    @FXML
    private TableView<Review> table;

    @FXML
    private TableColumn<Review, Double> ratingColumn;

    @FXML
    private TableColumn<Review, String> commentColumn;

    @FXML
    private TableColumn<Review, Timestamp> timestampColumn;

    @FXML
    private BarChart<Double, Double> barChart;

    @FXML
    private CategoryAxis ratingAxis;

    @FXML
    private NumberAxis percentageAxis;

    @FXML
    private RadioButton rating1;

    @FXML
    private RadioButton rating2;

    @FXML
    private RadioButton rating3;

    @FXML
    private RadioButton rating4;

    @FXML
    private RadioButton rating5;

    @FXML
    private TextField comment;

    @FXML
    private Button saveButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Button backButton;

    private Course courseSelected;

    @FXML
    private void initialize() {
        CourseService courseService = new CourseService();
        courseSelected = courseService.getCourse();
        String courseTitle = courseSelected.getSubject() + " " + courseSelected.getNumber() + ": " + courseSelected.getName();
        course.setText(courseTitle);

        populateTable();

        // IntelliJ's optimization: Collapse loop with stream 'forEach()'
        List<RadioButton> buttons = Arrays.asList(rating1, rating2, rating3, rating4, rating5);
        buttons.forEach(button -> button.setOnAction(event -> {
            buttons.stream()
                    .filter(otherButton -> otherButton != button)
                    .forEach(otherButton -> otherButton.setSelected(false));
        }));
    }

    @FXML
    private void handleBackButton(ActionEvent event) {
        SceneUtil.switchScene(event, "course_search.fxml");
    }

    private void populateTable() {
        ReviewService reviewService = new ReviewService();
        List<Review> reviews = reviewService.getReviewsForCourse(courseSelected);
        ObservableList<Review> observableList = FXCollections.observableArrayList(reviews);

        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));
        commentColumn.setCellValueFactory(new PropertyValueFactory<>("comment"));
        timestampColumn.setCellValueFactory(new PropertyValueFactory<>("timestamp"));
        table.setItems(observableList);
    }

}
