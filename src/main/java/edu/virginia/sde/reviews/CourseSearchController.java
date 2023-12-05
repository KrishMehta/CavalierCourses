package edu.virginia.sde.reviews;

import javafx.application.Platform;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

import java.util.List;
import java.util.Optional;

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
    private TableColumn<Course, String> ratingColumn;

    @FXML
    private TextField subject;

    @FXML
    private TextField number;

    @FXML
    private TextField title;

    private static int courseID;

    public static int getCourseID() {
        return courseID;
    }

    public static void setCourseID(int courseID) {
        CourseSearchController.courseID = courseID;
    }

    @FXML
    private void initialize() {
        populateTable();

        // AI Agent: ChatGPT
        // Prompt: How do I retrieve the primary keys of a table view when clicking on a row
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                courseID = newSelection.getId();
                Stage stage = (Stage) table.getScene().getWindow();
                SceneUtil.switchScene(stage, "course_reviews.fxml");
            }
        });
    }

    @FXML
    private void handleSearchButton() {
        String subjectText = subject.getText().toLowerCase();
        String numberText = number.getText().toLowerCase();
        String titleText = title.getText().toLowerCase();

        CourseService courseService = new CourseService();
        List<Course> courses = courseService.getAllCourses();
        ObservableList<Course> coursesList = FXCollections.observableArrayList(courses);

        FilteredList<Course> filteredList = new FilteredList<>(coursesList, course -> {
            boolean subjectMatches = subjectText.isEmpty() || course.getSubject().toLowerCase().equals(subjectText);
            boolean numberMatches = numberText.isEmpty() || course.getNumber().toLowerCase().equals(numberText);
            boolean titleMatches = titleText.isEmpty() || course.getName().toLowerCase().contains(titleText);

            return subjectMatches && numberMatches && titleMatches;
        });
        table.setItems(filteredList);
    }

    @FXML
    private void handleAddCourseButton() {
        Dialog<ButtonType> popup = createPopUp();
        Optional<ButtonType> result = popup.showAndWait();
        if (result.isPresent() && result.get().getButtonData() == ButtonBar.ButtonData.OK_DONE) {
            GridPane grid = (GridPane) popup.getDialogPane().getContent();
            TextField subjectField = (TextField) grid.getChildren().get(1);
            TextField numberField = (TextField) grid.getChildren().get(3);
            TextField titleField = (TextField) grid.getChildren().get(5);

            String subject = subjectField.getText().toUpperCase().trim();
            String number = numberField.getText().trim();
            String title = titleField.getText().trim();

            if (isValidInput(subject, number, title)) {
                CourseService service = new CourseService();
                boolean courseAdded = service.addCourse(subject, number, title);
                if (courseAdded) {
                    populateTable();
                    popup.close();
                }
            } else {
                Alert alert = new Alert(AlertType.ERROR, "Invalid Input",
                        "Please enter valid course details.");
                alert.display();
            }
        }
    }

    @FXML
    private void handleMyReviewsButton(ActionEvent event) {
        SceneUtil.switchScene(event, "my_reviews.fxml");
    }

    @FXML
    private void handleLogOutButton(ActionEvent event) {
        SceneUtil.switchScene(event, "login.fxml");
    }

    public void populateTable() {
        CourseService courseService = new CourseService();
        List<Course> courses = courseService.getAllCourses();
        ObservableList<Course> coursesList = FXCollections.observableArrayList(courses);

        subjectColumn.setCellValueFactory(new PropertyValueFactory<>("subject"));
        numberColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("name"));

        ratingColumn.setCellValueFactory(cellData -> {
            Course course = cellData.getValue();
            Double rating = course.getRating();
            return rating != null
                    ? new ReadOnlyStringWrapper(String.format("%.2f", rating))
                    : new ReadOnlyStringWrapper();
        });

        table.setItems(coursesList);
    }

    private Dialog<ButtonType> createPopUp() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Add Course");

        ButtonType addButton = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(addButton, cancelButton);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 100, 10, 20));

        TextField subject = new TextField();
        subject.setPromptText("CS");
        TextField number = new TextField();
        number.setPromptText("3140");
        TextField title = new TextField();
        title.setPromptText("Software Development Essentials");

        grid.add(new Label("Course Subject:"), 0, 0);
        grid.add(subject, 1, 0);
        grid.add(new Label("Course Number:"), 0, 1);
        grid.add(number, 1, 1);
        grid.add(new Label("Course Title:"), 0, 2);
        grid.add(title, 1, 2);

        dialog.getDialogPane().setContent(grid);

        return dialog;
    }

    private boolean isValidInput(String subject, String number, String title) {
        boolean isSubjectValid = subject.matches("[a-zA-Z]{2,4}");
        boolean isNumberValid = number.matches("\\d{4}");
        boolean isTitleValid = !title.isEmpty() && title.length() <= 50;

        return isSubjectValid && isNumberValid && isTitleValid;
    }

    public void handleCloseButton(ActionEvent event) {
        Platform.exit();
    }
}