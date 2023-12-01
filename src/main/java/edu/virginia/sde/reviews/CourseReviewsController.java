package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.sql.Timestamp;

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

    @FXML
    private void initialize() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Course> query = session.createQuery("FROM Course course WHERE course.id = :id", Course.class);
            query.setParameter("id", CourseSearchController.getCourseID());
            Course coursePicked = query.getSingleResult();
            String courseTitle = coursePicked.getSubject() + " " + coursePicked.getNumber() + ": " + coursePicked.getName();
            course.setText(courseTitle);
        }
    }

    @FXML
    private void handleBackButton(ActionEvent event) {
        SceneUtil.switchScene(event, "course_search.fxml");
    }

}
