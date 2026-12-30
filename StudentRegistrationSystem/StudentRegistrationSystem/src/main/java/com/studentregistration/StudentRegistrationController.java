package com.studentregistration;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.LocalDate;

public class StudentRegistrationController {

    @FXML private TextField studentIdField;
    @FXML private TextField nameField;
    @FXML private ComboBox<String> genderComboBox;
    @FXML private DatePicker dobPicker;
    @FXML private TextField courseField;
    @FXML private TextField phoneField;
    @FXML private Label statusLabel;

    @FXML
    private void initialize() {
        genderComboBox.getItems().setAll("Male", "Female", "Other");
        statusLabel.setText("Ready to register student.");
        statusLabel.getStyleClass().removeAll("error-message", "success-message");
    }

    @FXML
    private void handleRegister() {
        String studentId = studentIdField.getText().trim();
        String fullName = nameField.getText().trim();
        String gender = genderComboBox.getValue();
        LocalDate dateOfBirth = dobPicker.getValue();
        String course = courseField.getText().trim();
        String phone = phoneField.getText().trim();

        if (studentId.isEmpty() || fullName.isEmpty() || gender == null
                || dateOfBirth == null || course.isEmpty() || phone.isEmpty()) {
            showError("Please complete all fields.");
            return;
        }

        if (!phone.matches("[0-9]{10,15}")) {
            showError("Phone number must contain 10 to 15 digits.");
            return;
        }

        if (dateOfBirth.isAfter(LocalDate.now())) {
            showError("Date of birth cannot be in the future.");
            return;
        }

        showSuccess("Registration details validated successfully for " + fullName + ".");
    }

    @FXML
    private void handleClear() {
        studentIdField.clear();
        nameField.clear();
        genderComboBox.getSelectionModel().clearSelection();
        dobPicker.setValue(null);
        courseField.clear();
        phoneField.clear();

        statusLabel.setText("Form cleared. Ready to register student.");
        statusLabel.getStyleClass().removeAll("error-message", "success-message");
    }

    private void showError(String message) {
        statusLabel.setText(message);
        statusLabel.getStyleClass().remove("success-message");
        if (!statusLabel.getStyleClass().contains("error-message")) {
            statusLabel.getStyleClass().add("error-message");
        }
    }

    private void showSuccess(String message) {
        statusLabel.setText(message);
        statusLabel.getStyleClass().remove("error-message");
        if (!statusLabel.getStyleClass().contains("success-message")) {
            statusLabel.getStyleClass().add("success-message");
        }
    }
}
