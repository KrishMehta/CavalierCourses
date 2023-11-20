package edu.virginia.sde.reviews;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Class created by Krish
 */

public class CourseReviewsApplication extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        // TODO: Add FXML file name and set title
        FXMLLoader loader = new FXMLLoader(getClass().getResource(""));
        Scene scene = new Scene(loader.load());
        stage.setTitle("");
        stage.setScene(scene);
        stage.show();
    }

}
