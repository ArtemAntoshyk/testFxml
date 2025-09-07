package devtitans.antoshchuk.demo34.controller;

import devtitans.antoshchuk.demo34.model.Film;
import devtitans.antoshchuk.demo34.service.FilmService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class FormController extends Controller {

    @FXML
    private TextField countryField;

    @FXML
    private TextField ratingField;

    @FXML
    private TextField titleField;

    @FXML
    private TextField yearField;

    private FilmService filmService = new FilmService();

    @FXML
    void addNewFilm(ActionEvent event) {
        String title = titleField.getText();
        String country = countryField.getText();
        int year = Integer.parseInt(yearField.getText());
        int rating = Integer.parseInt(ratingField.getText());
        Film film = new Film(title, country, year, rating);

        filmService.getFilmStorage().addFilm(film);
        CatalogController catalogController = (CatalogController) getController("catalog.fxml");

        catalogController.updateListView(filmService.getFilmStorage().getFilms());
    }
}
