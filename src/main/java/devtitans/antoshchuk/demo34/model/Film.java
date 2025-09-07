package devtitans.antoshchuk.demo34.model;

public class Film {
    private String title;
    private String country;
    private int year;
    private int rating;

    public Film(String title, String country, int year, int rating) {
        this.title = title;
        this.country = country;
        this.year = year;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public int getYear() {
        return year;
    }

    public int getRating() {
        return rating;
    }

    public String toString() {
        return title + "("+year+")";
    }
}
