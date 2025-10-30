package com.movieapp;

import com.movieapp.model.Movie;
import com.movieapp.model.Show;
import com.movieapp.model.Seat;
import com.movieapp.services.MovieService;
import com.movieapp.services.ShowService;
import com.movieapp.services.SeatService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDateTime;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //initializeSampleData(); // Run to insert data
        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Movie Booking System");
        stage.setScene(scene);
        stage.show();
    }

    private void initializeSampleData() {
        MovieService movieService = new MovieService();
        ShowService showService = new ShowService();
        SeatService seatService = new SeatService();

        // Only insert if no movies exist to avoid duplicates
        if (movieService.getAllMovies().isEmpty()) {
            // Movie 1
            Movie movie1 = new Movie();
            movie1.setTitle("The Matrix");
            movie1.setDescription("A sci-fi action film about a simulated reality.");
            movieService.saveMovie(movie1);

            // Movie 2
            Movie movie2 = new Movie();
            movie2.setTitle("Inception");
            movie2.setDescription("A mind-bending thriller about dream infiltration.");
            movieService.saveMovie(movie2);

            // Movie 3
            Movie movie3 = new Movie();
            movie3.setTitle("Avengers: Endgame");
            movie3.setDescription("Superheroes unite to reverse Thanos' actions.");
            movieService.saveMovie(movie3);

            // Shows for Movie 1
            Show show1 = new Show();
            show1.setMovie(movie1);
            show1.setShowTime(LocalDateTime.now().plusDays(1).withHour(14).withMinute(0));
            showService.saveShow(show1);

            Show show2 = new Show();
            show2.setMovie(movie1);
            show2.setShowTime(LocalDateTime.now().plusDays(1).withHour(18).withMinute(0));
            showService.saveShow(show2);

            // Shows for Movie 2
            Show show3 = new Show();
            show3.setMovie(movie2);
            show3.setShowTime(LocalDateTime.now().plusDays(2).withHour(15).withMinute(0));
            showService.saveShow(show3);

            // Shows for Movie 3
            Show show4 = new Show();
            show4.setMovie(movie3);
            show4.setShowTime(LocalDateTime.now().plusDays(3).withHour(16).withMinute(0));
            showService.saveShow(show4);

            // Seats for Show 1 (20 seats)
            for (int i = 1; i <= 20; i++) {
                Seat seat = new Seat();
                seat.setShow(show1);
                seat.setSeatNumber("A" + i);
                seat.setBooked(false);
                seatService.saveSeat(seat);
            }

            // Seats for Show 2 (20 seats)
            for (int i = 1; i <= 20; i++) {
                Seat seat = new Seat();
                seat.setShow(show2);
                seat.setSeatNumber("B" + i);
                seat.setBooked(false);
                seatService.saveSeat(seat);
            }

            // Seats for Show 3 (20 seats)
            for (int i = 1; i <= 20; i++) {
                Seat seat = new Seat();
                seat.setShow(show3);
                seat.setSeatNumber("C" + i);
                seat.setBooked(false);
                seatService.saveSeat(seat);
            }

            // Seats for Show 4 (20 seats)
            for (int i = 1; i <= 20; i++) {
                Seat seat = new Seat();
                seat.setShow(show4);
                seat.setSeatNumber("D" + i);
                seat.setBooked(false);
                seatService.saveSeat(seat);
            }
        }
    }

    public static void main(String[] args) {
        launch();
    }
}