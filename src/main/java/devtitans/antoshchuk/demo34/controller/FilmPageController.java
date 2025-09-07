package devtitans.antoshchuk.demo34.controller;

import devtitans.antoshchuk.demo34.model.Film;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class FilmPageController extends Controller {

    @FXML
    private Label countryLbl;

    @FXML
    private Label ratingLbl;

    @FXML
    private Label titleLbl;

    @FXML
    private Label yearLbl;

    @FXML
    void backToCatalog(ActionEvent event) throws IOException {
        changeScene("catalog.fxml", (Stage) countryLbl.getScene().getWindow());

    }

    public void setData(Film film) {
        titleLbl.setText(film.getTitle());
        countryLbl.setText(film.getCountry());
        yearLbl.setText(film.getYear()+"");
        ratingLbl.setText(film.getRating()+"");
    }

}
