
package com.dealership;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.SQLException;

public class Main extends Application {

    private final CarDAO carDAO = new CarDAO();

    private final ObservableList<Car> carList =
            FXCollections.observableArrayList();

    private TableView<Car> table;

    private TextField brandField;
    private TextField modelField;
    private TextField yearField;
    private TextField registrationField;
    private TextField priceField;
    private TextField searchField;

    private ComboBox<String> statusBox;

    private Label totalCarsLabel;

    @Override
    public void start(Stage stage) {

        Label heading = new Label(
            "CAR DEALERSHIP MANAGEMENT SYSTEM"
        );

        heading.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );

        HBox header = new HBox(heading);

        header.setPadding(new Insets(20));

        header.setStyle(
            "-fx-background-color: #172554;"
        );

        // CAR INPUT FIELDS

        brandField = new TextField();
        brandField.setPromptText("Car Brand");

        modelField = new TextField();
        modelField.setPromptText("Car Model");

        yearField = new TextField();
        yearField.setPromptText("Manufacturing Year");

        registrationField = new TextField();
        registrationField.setPromptText("Registration Number");

        priceField = new TextField();
        priceField.setPromptText("Price");

        statusBox = new ComboBox<>();

        statusBox.getItems().addAll(
            "AVAILABLE", "SOLD"
        );

        statusBox.setValue("AVAILABLE");

        VBox form = new VBox(
            10,
            new Label("Car Details"),
            brandField,
            modelField,
            yearField,
            registrationField,
            priceField,
            statusBox
        );

        form.setPadding(new Insets(15));
        form.setPrefWidth(230);

        // BUTTONS

        Button addButton = new Button("Add Car");
        Button updateButton = new Button("Update Car");
        Button deleteButton = new Button("Delete Car");
        Button clearButton = new Button("Clear");

        addButton.setMaxWidth(Double.MAX_VALUE);
        updateButton.setMaxWidth(Double.MAX_VALUE);
        deleteButton.setMaxWidth(Double.MAX_VALUE);
        clearButton.setMaxWidth(Double.MAX_VALUE);

        form.getChildren().addAll(
            addButton,
            updateButton,
            deleteButton,
            clearButton
        );

        // CAR TABLE

        table = new TableView<>();

        table.setItems(carList);

        TableColumn<Car, Integer> idCol =
            new TableColumn<>("ID");

        idCol.setCellValueFactory(
            data -> new javafx.beans.property
                .SimpleIntegerProperty(
                    data.getValue().getCarId()
                ).asObject()
        );

        TableColumn<Car, String> brandCol =
            new TableColumn<>("Brand");

        brandCol.setCellValueFactory(
            data -> new javafx.beans.property
                .SimpleStringProperty(
                    data.getValue().getBrand()
                )
        );

        TableColumn<Car, String> modelCol =
            new TableColumn<>("Model");

        modelCol.setCellValueFactory(
            data -> new javafx.beans.property
                .SimpleStringProperty(
                    data.getValue().getModel()
                )
        );

        TableColumn<Car, Integer> yearCol =
            new TableColumn<>("Year");

        yearCol.setCellValueFactory(
            data -> new javafx.beans.property
                .SimpleIntegerProperty(
                    data.getValue().getYear()
                ).asObject()
        );

        TableColumn<Car, String> regCol =
            new TableColumn<>("Registration");

        regCol.setCellValueFactory(
            data -> new javafx.beans.property
                .SimpleStringProperty(
                    data.getValue().getRegistrationNumber()
                )
        );

        TableColumn<Car, Double> priceCol =
            new TableColumn<>("Price");

        priceCol.setCellValueFactory(
            data -> new javafx.beans.property
                .SimpleDoubleProperty(
                    data.getValue().getPrice()
                ).asObject()
        );

        TableColumn<Car, String> statusCol =
            new TableColumn<>("Status");

        statusCol.setCellValueFactory(
            data -> new javafx.beans.property
                .SimpleStringProperty(
                    data.getValue().getStatus()
                )
        );

        table.getColumns().addAll(
            idCol,
            brandCol,
            modelCol,
            yearCol,
            regCol,
            priceCol,
            statusCol
        );

        table.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        // SEARCH SECTION

        searchField = new TextField();

        searchField.setPromptText(
            "Search by brand, model or registration..."
        );

        Button searchButton = new Button("Search");
        Button refreshButton = new Button("Refresh");

        HBox searchBox = new HBox(
            10,
            searchField,
            searchButton,
            refreshButton
        );

        totalCarsLabel = new Label("Total Cars: 0");

        totalCarsLabel.setStyle(
            "-fx-font-size: 16px;"
        );

        VBox rightPanel = new VBox(
            15,
            totalCarsLabel,
            searchBox,
            table
        );

        rightPanel.setPadding(new Insets(15));

        VBox.setVgrow(table, Priority.ALWAYS);

        HBox.setHgrow(searchField, Priority.ALWAYS);

        HBox mainContent = new HBox(
            10,
            form,
            rightPanel
        );

        HBox.setHgrow(rightPanel, Priority.ALWAYS);

        // MAIN LAYOUT

        BorderPane root = new BorderPane();

        root.setTop(header);
        root.setCenter(mainContent);

        // BUTTON ACTIONS

        addButton.setOnAction(e -> addCar());

        updateButton.setOnAction(e -> updateCar());

        deleteButton.setOnAction(e -> deleteCar());

        clearButton.setOnAction(e -> clearFields());

        searchButton.setOnAction(e -> searchCars());

        searchField.setOnAction(e -> searchCars());

        refreshButton.setOnAction(e -> loadCars());

        // SELECT CAR FROM TABLE

        table.getSelectionModel()
             .selectedItemProperty()
             .addListener((obs, oldCar, selectedCar) -> {

            if (selectedCar != null) {

                brandField.setText(
                    selectedCar.getBrand()
                );

                modelField.setText(
                    selectedCar.getModel()
                );

                yearField.setText(
                    String.valueOf(selectedCar.getYear())
                );

                registrationField.setText(
                    selectedCar.getRegistrationNumber()
                );

                priceField.setText(
                    String.valueOf(selectedCar.getPrice())
                );

                statusBox.setValue(
                    selectedCar.getStatus()
                );
            }
        });

        // LOAD DATABASE RECORDS

        loadCars();

        Scene scene = new Scene(root, 1100, 650);

        stage.setTitle(
            "Car Dealership Management System"
        );

        stage.setScene(scene);

        stage.show();
    }

    // ADD CAR

    private void addCar() {

        try {

            Car car = readForm(0);

            carDAO.addCar(car);

            showMessage(
                "Success",
                "Car added successfully."
            );

            clearFields();

            loadCars();

        } catch (Exception e) {

            showMessage("Error", e.getMessage());
        }
    }

    // UPDATE CAR

    private void updateCar() {

        Car selected = table.getSelectionModel()
                            .getSelectedItem();

        if (selected == null) {

            showMessage(
                "Warning",
                "Select a car first."
            );

            return;
        }

        try {

            Car car = readForm(selected.getCarId());

            carDAO.updateCar(car);

            showMessage(
                "Success",
                "Car updated successfully."
            );

            clearFields();

            loadCars();

        } catch (Exception e) {

            showMessage("Error", e.getMessage());
        }
    }

    // DELETE CAR

    private void deleteCar() {

        Car selected = table.getSelectionModel()
                            .getSelectedItem();

        if (selected == null) {

            showMessage(
                "Warning",
                "Select a car first."
            );

            return;
        }

        Alert confirm = new Alert(
            Alert.AlertType.CONFIRMATION,
            "Are you sure you want to delete this car?"
        );

        confirm.showAndWait().ifPresent(response -> {

            if (response == ButtonType.OK) {

                try {

                    carDAO.deleteCar(
                        selected.getCarId()
                    );

                    showMessage(
                        "Success",
                        "Car deleted successfully."
                    );

                    clearFields();

                    loadCars();

                } catch (Exception e) {

                    showMessage(
                        "Error",
                        e.getMessage()
                    );
                }
            }
        });
    }

    // READ INPUT DATA

    private Car readForm(int id) {

        String brand = brandField.getText().trim();

        String model = modelField.getText().trim();

        String registration =
            registrationField.getText().trim();

        if (brand.isEmpty()
                || model.isEmpty()
                || registration.isEmpty()
                || yearField.getText().isBlank()
                || priceField.getText().isBlank()) {

            throw new IllegalArgumentException(
                "Please fill in all car details."
            );
        }

        int year = Integer.parseInt(
            yearField.getText().trim()
        );

        double price = Double.parseDouble(
            priceField.getText().trim()
        );

        if (year < 1886 || year > 2100 || price <= 0) {

            throw new IllegalArgumentException(
                "Enter a valid year and positive price."
            );
        }

        return new Car(
            id,
            brand,
            model,
            year,
            registration,
            price,
            statusBox.getValue()
        );
    }

    // LOAD ALL CARS

    private void loadCars() {

        try {

            carList.setAll(
                carDAO.getAllCars()
            );

            totalCarsLabel.setText(
                "Total Cars: " + carList.size()
            );

        } catch (SQLException e) {

            showMessage(
                "Database Error",
                e.getMessage()
            );
        }
    }

    // SEARCH CARS

    private void searchCars() {

        try {

            carList.setAll(
                carDAO.searchCars(
                    searchField.getText().trim()
                )
            );

            totalCarsLabel.setText(
                "Search Results: " + carList.size()
            );

        } catch (SQLException e) {

            showMessage(
                "Search Error",
                e.getMessage()
            );
        }
    }

    // CLEAR INPUT FIELDS

    private void clearFields() {

        brandField.clear();
        modelField.clear();
        yearField.clear();
        registrationField.clear();
        priceField.clear();

        statusBox.setValue("AVAILABLE");

        table.getSelectionModel().clearSelection();
    }

    // DISPLAY MESSAGES

    private void showMessage(
            String title, String message) {

        Alert alert = new Alert(
            Alert.AlertType.INFORMATION
        );

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    // MAIN METHOD

    public static void main(String[] args) {

       launch(args);
    }
}
