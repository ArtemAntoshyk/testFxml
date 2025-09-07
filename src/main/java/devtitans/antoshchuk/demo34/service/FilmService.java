package devtitans.antoshchuk.demo34.service;

import devtitans.antoshchuk.demo34.storage.FilmStorage;

public class FilmService {
    private static FilmStorage filmStorage = new FilmStorage();

    public FilmStorage getFilmStorage() {
        return filmStorage;
    }
}
