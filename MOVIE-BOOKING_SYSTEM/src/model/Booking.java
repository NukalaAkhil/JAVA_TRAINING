
package model;

public class Booking {

    private int userId;
    private int showId;
    private int seatsBooked;
    private double totalAmount;
    private String bookingStatus;

    public Booking(int userId,
                   int showId,
                   int seatsBooked,
                   double totalAmount,
                   String bookingStatus) {

        this.userId = userId;
        this.showId = showId;
        this.seatsBooked = seatsBooked;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
    }

    public int getUserId() {
        return userId;
    }

    public int getShowId() {
        return showId;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }
}