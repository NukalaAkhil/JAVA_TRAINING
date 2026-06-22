
package model;

public class Movie {

    private int movieId;
    private String movieName;
    private String language;
    private int duration;
    private double rating;

    public Movie() {
    }

    public Movie(String movieName,
                 String language,
                 int duration,
                 double rating) {

        this.movieName = movieName;
        this.language = language;
        this.duration = duration;
        this.rating = rating;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getLanguage() {
        return language;
    }

    public int getDuration() {
        return duration;
    }

    public double getRating() {
        return rating;
    }
}