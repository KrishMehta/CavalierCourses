package edu.virginia.sde.reviews;

import javafx.scene.control.Alert.AlertType;

/**
 * Class created by Krish
 */

public class Alert {

    private final javafx.scene.control.Alert alert;

    public Alert(AlertType alertType, String headerText, String contentText) {
        alert = new javafx.scene.control.Alert(alertType);
        alert.setTitle((alert.getAlertType() == AlertType.ERROR) ? "Error" : "Success");
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
    }

    public void display() {
        alert.showAndWait();
    }

}
