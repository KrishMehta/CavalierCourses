package edu.virginia.sde.reviews;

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
    private TableView<Course> table;

    @FXML
    private TableColumn<Course, String> subjectColumn;

    @FXML
    private TableColumn<Course, String> numberColumn;

    @FXML
    private TableColumn<Course, String> ratingColumn;

    @FXML
    private void initialize() {
        populateTable();

        // AI Agent: ChatGPT
        // Prompt: How to retrieve the primary keys of a tableView when clicking on a row
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                Stage stage = (Stage) table.getScene().getWindow();
                SceneUtil.switchScene(stage,"course_reviews.fxml");
            }
        });
    }

    public void populateTable() {
        CourseService courseService = new CourseService();
        List<Course> allCourses = courseService.getAllCourses();
        ObservableList<Course> observableList = FXCollections.observableArrayList(allCourses);

        subjectColumn.setCellValueFactory(new PropertyValueFactory<>("subject"));
        numberColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));
        table.setItems(observableList);
    }
    @FXML
    private void handleBackButton(ActionEvent event) {
        SceneUtil.switchScene(event, "course_search.fxml");
    }

}
