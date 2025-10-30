package com.movieapp.controllers;

import com.movieapp.AppContext;
import com.movieapp.MainApp;
import com.movieapp.model.Booking;
import com.movieapp.model.Movie;
import com.movieapp.services.BookingService;
import com.movieapp.services.MovieService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class MoviesController {
    @FXML
    private ListView<Movie> moviesListView;
    @FXML
    private ListView<String> bookingsListView;

    private MovieService movieService = new MovieService();
    private BookingService bookingService = new BookingService();

    private ObservableList<Movie> moviesObservable = FXCollections.observableArrayList();
    private ObservableList<String> bookingsObservable = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        loadMovies();
        loadBookings();
        moviesListView.setOnMouseClicked(event -> {
            Movie selected = moviesListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                AppContext.selectedMovie = selected;
                loadScene("/shows.fxml");
            }
        });
    }

    private void loadMovies() {
        List<Movie> movies = movieService.getAllMovies();
        moviesObservable.setAll(movies);
        moviesListView.setItems(moviesObservable);
    }

    private void loadBookings() {
        List<Booking> bookings = bookingService.getBookingsByCustomer(AppContext.currentUser);
        bookingsObservable.clear();
        for (Booking b : bookings) {
            String info = b.getSeat().getShow().getMovie().getTitle() + " - " + b.getSeat().getShow().getShowTime() + " - Seat: " + b.getSeat().getSeatNumber();
            bookingsObservable.add(info);
        }
        bookingsListView.setItems(bookingsObservable);
    }

    @FXML
    private void handleLogout() {
        AppContext.currentUser = null;
        loadScene("/login.fxml");
    }

    private void loadScene(String fxml) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource(fxml));
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            Stage stage = (Stage) moviesListView.getScene().getWindow();
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}