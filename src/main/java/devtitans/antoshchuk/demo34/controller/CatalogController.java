package devtitans.antoshchuk.demo34.controller;

import devtitans.antoshchuk.demo34.model.Film;
import devtitans.antoshchuk.demo34.service.FilmService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class CatalogController extends Controller implements Initializable {

    @FXML
    private ComboBox<String> countryBox;

    @FXML
    private ListView<Film> filmsList;

    @FXML
    void clear(ActionEvent event) {

    }

    @FXML
    void doFilter(ActionEvent event) {

    }

    private FilmService filmService = new FilmService();

    @FXML
    void getDetails(ActionEvent event) throws IOException {
        int index = filmsList.getSelectionModel().getSelectedIndex();
        Film film = filmsList.getItems().get(index);

        changeScene("film-page.fxml", (Stage) filmsList.getScene().getWindow());
        FilmPageController filmPageController = (FilmPageController) getController("film-page.fxml");
        filmPageController.setData(film);

    }

    @FXML
    void remove(ActionEvent event) {

    }

    @FXML
    void addNew(ActionEvent event) throws IOException {
        openWindow("form.fxml", "Add Film");
    }

    public void updateListView(List<Film> films) {
        ObservableList<Film> observableList = FXCollections.observableList(films);
        filmsList.setItems(observableList);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        addLoadedSceneWithController("catalog.fxml", this);
        updateListView(filmService.getFilmStorage().getFilms());

    }
}
