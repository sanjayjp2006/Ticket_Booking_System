package com.movieapp.controllers;

import com.movieapp.AppContext;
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

public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;

    private UserService userService = new UserService();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        Customer customer = userService.login(username, password);
        if (customer != null) {
            AppContext.currentUser = customer;
            loadScene("/movies.fxml");
        } else {
            showAlert("Invalid credentials");
        }
    }

    @FXML
    private void handleSignup() {
        loadScene("/signup.fxml");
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
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.show();
    }
}