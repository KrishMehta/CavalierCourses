package edu.virginia.sde.reviews;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Class created by Krish
 */

public class SceneUtil {

    public static void switchScene(ActionEvent event, String path) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneUtil.class.getResource(path));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
