package model;

public class Show {

    private int showId;
    private int movieId;
    private int theatreId;
    private String showTime;
    private int availableSeats;
    private double ticketPrice;

    public Show() {
    }

    public Show(int movieId,
                int theatreId,
                String showTime,
                int availableSeats,
                double ticketPrice) {

        this.movieId = movieId;
        this.theatreId = theatreId;
        this.showTime = showTime;
        this.availableSeats = availableSeats;
        this.ticketPrice = ticketPrice;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getTheatreId() {
        return theatreId;
    }

    public void setTheatreId(int theatreId) {
        this.theatreId = theatreId;
    }

    public String getShowTime() {
        return showTime;
    }

    public void setShowTime(String showTime) {
        this.showTime = showTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}