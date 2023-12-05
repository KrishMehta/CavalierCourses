package edu.virginia.sde.reviews;

import javafx.application.Platform;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.List;

public class MyReviewsController {

    @FXML
    private TableView<Review> table;

    @FXML
    private TableColumn<Review, String> subjectColumn;

    @FXML
    private TableColumn<Review, String> numberColumn;

    @FXML
    private TableColumn<Review, String> ratingColumn;

    private User user;

    @FXML
    private void initialize() {
        UserService userService = new UserService();
        user = userService.getUser();

        populateTable();

        // AI Agent: ChatGPT
        // Prompt: How do I retrieve the primary keys of a table view when clicking on a row
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                CourseService courseService = new CourseService();
                Course course = courseService.getCourse(newSelection.getCourse());
                CourseSearchController.setCourseID(course.getId());
                Stage stage = (Stage) table.getScene().getWindow();
                SceneUtil.switchScene(stage, "course_reviews.fxml");
            }
        });
    }

    public void populateTable() {
        ReviewService reviewService = new ReviewService();
        List<Review> reviews = reviewService.getReviewsForReviewer(user);
        ObservableList<Review> reviewsObservableList = FXCollections.observableArrayList(reviews);

        subjectColumn.setCellValueFactory(cellData ->
                new ReadOnlyStringWrapper(cellData.getValue().getCourse().getSubject()));
        numberColumn.setCellValueFactory(cellData ->
                new ReadOnlyStringWrapper(cellData.getValue().getCourse().getNumber()));
        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));

        table.setItems(reviewsObservableList);
    }

    @FXML
    private void handleBackButton(ActionEvent event) {
        SceneUtil.switchScene(event, "course_search.fxml");
    }

    @FXML
    public void handleCloseButton(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    private void handleLogOutButton(ActionEvent event) {
        SceneUtil.switchScene(event, "login.fxml");
    }

}