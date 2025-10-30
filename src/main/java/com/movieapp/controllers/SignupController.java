package com.movieapp.controllers;

import com.movieapp.MainApp;
import com.movieapp.model.Customer;
import com.movieapp.services.UserService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class SignupController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;

    private UserService userService = new UserService();

    @FXML
    private void handleSignup() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        if (userService.getCustomerByUsername(username) != null) {
            showAlert("Username already exists");
            return;
        }
        Customer customer = new Customer();
        customer.setUsername(username);
        customer.setPassword(password);
        userService.register(customer);
        showAlert("Signup successful. Please login.");
        loadScene("/login.fxml");
    }

    @FXML
    private void handleBackToLogin() {
        loadScene("/login.fxml");
    }

    private void loadScene(String fxml) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource(fxml));
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.show();
    }
}