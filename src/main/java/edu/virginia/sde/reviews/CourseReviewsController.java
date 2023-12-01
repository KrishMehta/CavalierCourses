package edu.virginia.sde.reviews;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import javax.swing.text.TableView;

public class CourseReviewsController {

    @FXML
    private Text course;

    @FXML
    private TableView table;

    @FXML
    private TableColumn ratingColumn;

    @FXML
    private TableColumn commentColumn;

    @FXML
    private TableColumn timestampColumn;

    @FXML
    private BarChart barChart;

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

}
