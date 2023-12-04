package edu.virginia.sde.reviews;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;

public class CourseReviewsController {

    @FXML
    private Text course;

    @FXML
    private Text averageRating;

    @FXML
    private TableView<Review> table;

    @FXML
    private TableColumn<Review, Double> ratingColumn;

    @FXML
    private TableColumn<Review, String> commentColumn;

    @FXML
    private TableColumn<Review, Timestamp> timestampColumn;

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

    private Course courseSelected;

    private User reviewer;

    @FXML
    private void initialize() {
        UserService userService = new UserService();
        reviewer = userService.getUser();

        CourseService courseService = new CourseService();
        courseSelected = courseService.getCourse();

        String courseTitle = courseSelected.getSubject() + " " + courseSelected.getNumber() + ": " + courseSelected.getName();
        course.setText(courseTitle);

        ReviewService reviewService = new ReviewService();
        OptionalDouble optionalAverageRating = reviewService.getAverageRatingForCourse(courseSelected);
        if (optionalAverageRating.isPresent()) {
            averageRating.setText(String.format("%.2f", optionalAverageRating.getAsDouble()));
        }

        if (reviewService.doesReviewAlreadyExist(courseSelected, reviewer)) {
            Review review = reviewService.getReview(courseSelected, reviewer);
            double ratingValue = review.getRating();
            String commentText = review.getComment();

            Map<Double, RadioButton> ratingButton = Map.of(
                    1.0, rating1,
                    2.0, rating2,
                    3.0, rating3,
                    4.0, rating4,
                    5.0, rating5
            );

            RadioButton selectedButton = ratingButton.get(ratingValue);
            selectedButton.setSelected(true);
            comment.setText(commentText);
        }

        populateTable();

        // IntelliJ's optimization: Collapse loop with stream 'forEach()'
        List<RadioButton> buttons = Arrays.asList(rating1, rating2, rating3, rating4, rating5);
        buttons.forEach(button -> button.setOnAction(event -> buttons.stream()
                .filter(otherButton -> otherButton != button)
                .forEach(otherButton -> otherButton.setSelected(false))));
    }

    @FXML
    private void handleSaveButton() {
        Map<RadioButton, Double> buttonRating = Map.of(
                rating1, 1.0,
                rating2, 2.0,
                rating3, 3.0,
                rating4, 4.0,
                rating5, 5.0
        );

        double rating = buttonRating.entrySet().stream()
                .filter(entry -> entry.getKey().isSelected())
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow(() -> {
                    Alert alert = new Alert(AlertType.ERROR, "No Rating Selected",
                            "Please rate the course!");
                    alert.display();
                    return new IllegalStateException("No Rating Selected");
                });

        String commentText = comment.getText();

        Timestamp timestamp = new Timestamp(System.currentTimeMillis());

        ReviewService reviewService = new ReviewService();
        reviewService.saveReview(rating, commentText, timestamp, courseSelected, reviewer);

        OptionalDouble optionalAverageRating = reviewService.getAverageRatingForCourse(courseSelected);
        if (optionalAverageRating.isPresent()) {
            averageRating.setText(String.format("%.2f", optionalAverageRating.getAsDouble()));
        }

        populateTable();
    }

    @FXML
    private void handleDeleteButton() {
        ReviewService reviewService = new ReviewService();
        reviewService.deleteReview(courseSelected, reviewer);

        List<RadioButton> buttons = Arrays.asList(rating1, rating2, rating3, rating4, rating5);
        buttons.forEach(button -> button.setSelected(false));

        comment.setText(null);

        OptionalDouble optionalAverageRating = reviewService.getAverageRatingForCourse(courseSelected);
        if (optionalAverageRating.isPresent()) {
            averageRating.setText(String.format("%.2f", optionalAverageRating.getAsDouble()));
        } else {
            averageRating.setText(null);
        }

        populateTable();
    }

    @FXML
    private void handleCourseSearchButton(ActionEvent event) {
        SceneUtil.switchScene(event, "course_search.fxml");
    }

    @FXML
    private void handleMyReviewsButton(ActionEvent event) {
        SceneUtil.switchScene(event, "course_search.fxml");
    }

    private void populateTable() {
        ReviewService reviewService = new ReviewService();
        List<Review> reviews = reviewService.getReviewsForCourse(courseSelected);
        ObservableList<Review> observableList = FXCollections.observableArrayList(reviews);

        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));
        commentColumn.setCellValueFactory(new PropertyValueFactory<>("comment"));
        commentColumn.setCellFactory(column -> {
            var cell = new TableCell<Review, String>();
            Text text = new Text();
            cell.setGraphic(text);
            cell.setPrefHeight(Control.USE_COMPUTED_SIZE);
            text.wrappingWidthProperty().bind(commentColumn.widthProperty());
            text.textProperty().bind(cell.itemProperty());
            return cell;
        });
        timestampColumn.setCellValueFactory(new PropertyValueFactory<>("timestamp"));
        table.setItems(observableList);
    }

}
