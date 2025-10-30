package com.movieapp.controllers;

import com.movieapp.AppContext;
import com.movieapp.MainApp;
import com.movieapp.model.Show;
import com.movieapp.services.ShowService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class ShowsController {
    @FXML
    private ListView<Show> showsListView;

    private ShowService showService = new ShowService();

    private ObservableList<Show> showsObservable = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        loadShows();
        showsListView.setOnMouseClicked(event -> {
            Show selected = showsListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                AppContext.selectedShow = selected;
                loadScene("/seats.fxml");
            }
        });
    }

    private void loadShows() {
        List<Show> shows = showService.getShowsByMovie(AppContext.selectedMovie);
        showsObservable.setAll(shows);
        showsListView.setItems(showsObservable);
    }

    @FXML
    private void handleBack() {
        loadScene("/movies.fxml");
    }

    private void loadScene(String fxml) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource(fxml));
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            Stage stage = (Stage) showsListView.getScene().getWindow();
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}