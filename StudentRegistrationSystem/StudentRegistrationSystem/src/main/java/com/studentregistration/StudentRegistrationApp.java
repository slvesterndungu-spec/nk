package com.studentregistration;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class StudentRegistrationApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        URL fxmlLocation = StudentRegistrationApp.class.getResource(
                "/fxml/StudentRegistration.fxml"
        );

        if (fxmlLocation == null) {
            throw new IllegalStateException(
                    "Cannot find /fxml/StudentRegistration.fxml. "
                    + "Check src/main/resources/fxml/StudentRegistration.fxml."
            );
        }

        Parent root = FXMLLoader.load(fxmlLocation);
        Scene scene = new Scene(root);

        stage.setTitle("Student Registration System");
        stage.setScene(scene);
        stage.setMinWidth(700);
        stage.setMinHeight(550);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
