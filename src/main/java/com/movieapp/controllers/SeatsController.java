package com.movieapp.controllers;

import com.movieapp.AppContext;
import com.movieapp.MainApp;
import com.movieapp.model.Booking;
import com.movieapp.model.Seat;
import com.movieapp.services.BookingService;
import com.movieapp.services.SeatService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class SeatsController {
    @FXML
    private GridPane seatsGrid;

    private SeatService seatService = new SeatService();
    private BookingService bookingService = new BookingService();

    @FXML
    private void initialize() {
        loadSeats();
    }

    private void loadSeats() {
        seatsGrid.getChildren().clear();
        List<Seat> seats = seatService.getSeatsByShow(AppContext.selectedShow);
        if (seats.isEmpty()) {
            for (int i = 1; i <= 20; i++) {
                Seat seat = new Seat();
                seat.setShow(AppContext.selectedShow);
                seat.setSeatNumber("A" + i);
                seat.setBooked(false);
                seatService.saveSeat(seat);
                seats.add(seat);
            }
        }

        int row = 0;
        int col = 0;
        for (Seat seat : seats) {
            Button button = new Button(seat.getSeatNumber());
            button.setPrefSize(50, 50);
            button.setPadding(new Insets(10));
            if (seat.isBooked()) {
                button.setStyle("-fx-background-color: red;");
                button.setDisable(true);
            } else {
                button.setStyle("-fx-background-color: green;");
                button.setOnAction(event -> bookSeat(seat));
            }
            seatsGrid.add(button, col, row);
            col++;
            if (col == 5) {
                col = 0;
                row++;
            }
        }
    }

    private void bookSeat(Seat seat) {
        if (!seat.isBooked()) {
            seat.setBooked(true);
            seatService.updateSeat(seat);
            Booking booking = new Booking();
            booking.setCustomer(AppContext.currentUser);
            booking.setSeat(seat);
            bookingService.saveBooking(booking);
            showAlert("Seat booked successfully");
            loadSeats();
        }
    }

    @FXML
    private void handleBack() {
        loadScene("/shows.fxml");
    }

    private void loadScene(String fxml) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource(fxml));
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            Stage stage = (Stage) seatsGrid.getScene().getWindow();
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