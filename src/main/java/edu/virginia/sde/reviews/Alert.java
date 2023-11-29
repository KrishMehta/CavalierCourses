package edu.virginia.sde.reviews;

import javafx.scene.control.Alert.AlertType;

/**
 * Class created by Krish
 */

public class Alert {

    private final javafx.scene.control.Alert alert;

    private final String headerText, contentText;

    public Alert(AlertType alertType, String headerText, String contentText) {
        alert = new javafx.scene.control.Alert(alertType);
        this.headerText = headerText;
        this.contentText = contentText;
    }

    public void display() {
        alert.setTitle((alert.getAlertType() == AlertType.ERROR) ? "Error" : "Success");
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.showAndWait();
    }

}
