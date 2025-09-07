package devtitans.antoshchuk.demo34.storage;

import devtitans.antoshchuk.demo34.model.Film;

import java.util.ArrayList;
import java.util.List;

public class FilmStorage {
    private ArrayList<Film> films;

    public FilmStorage() {
        films = new ArrayList<Film>();
    }

    public void addFilm(Film film) {
        films.add(film);
    }

    public ArrayList<Film> getFilms() {
        return films;
    }

    public Film getFilm(int index) {
        return films.get(index);
    }

    public void removeFilm(int index) {
        films.remove(index);
    }

    public ArrayList<String> getCountries(){
        ArrayList<String> countries = new ArrayList<>();
        for (int i = 0; i < films.size(); i++) {
            if(!countries.contains(films.get(i).getCountry())){
                countries.add(films.get(i).getCountry());
            }
        }
        return countries;
    }

    public ArrayList<Film> getFilmsByCountry(String country){
        ArrayList<Film> filmsByCountry = new ArrayList<>();
        for (int i = 0; i < films.size(); i++) {
            if(films.get(i).getCountry().equals(country)){}
        }
        return filmsByCountry;
    }
}
