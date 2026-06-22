
package dao;

import model.Booking;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookingDAO {

    public boolean bookTicket(Booking booking) {

        try (
                Connection con = DBConnection.getConnection()
        ) {

            String showQuery =
                    "SELECT available_seats, ticket_price FROM shows WHERE show_id=?";

            PreparedStatement ps1 =
                    con.prepareStatement(showQuery);

            ps1.setInt(1, booking.getShowId());

            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {

                System.out.println("Show not found!");
                return false;
            }

            int availableSeats =
                    rs.getInt("available_seats");

            double ticketPrice =
                    rs.getDouble("ticket_price");

            if (booking.getSeatsBooked() > availableSeats) {

                System.out.println("Not enough seats available!");
                return false;
            }

            double totalAmount =
                    booking.getSeatsBooked() * ticketPrice;

            String bookingQuery =
                    "INSERT INTO bookings(user_id,show_id,seats_booked,total_amount,booking_status) VALUES(?,?,?,?,?)";

            PreparedStatement ps2 =
                    con.prepareStatement(bookingQuery);

            ps2.setInt(1, booking.getUserId());
            ps2.setInt(2, booking.getShowId());
            ps2.setInt(3, booking.getSeatsBooked());
            ps2.setDouble(4, totalAmount);
            ps2.setString(5, "CONFIRMED");

            ps2.executeUpdate();

            String updateSeats =
                    "UPDATE shows SET available_seats=? WHERE show_id=?";

            PreparedStatement ps3 =
                    con.prepareStatement(updateSeats);

            ps3.setInt(
                    1,
                    availableSeats - booking.getSeatsBooked()
            );

            ps3.setInt(
                    2,
                    booking.getShowId()
            );

            ps3.executeUpdate();

            System.out.println(
                    "Booking Successful! Total Amount = ₹"
                            + totalAmount
            );

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public void viewBookings() {

        String query =
                "SELECT * FROM bookings";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(query);
                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                System.out.println("---------------------");

                System.out.println(
                        "Booking ID : "
                                + rs.getInt("booking_id"));

                System.out.println(
                        "User ID : "
                                + rs.getInt("user_id"));

                System.out.println(
                        "Show ID : "
                                + rs.getInt("show_id"));

                System.out.println(
                        "Seats Booked : "
                                + rs.getInt("seats_booked"));

                System.out.println(
                        "Total Amount : ₹"
                                + rs.getDouble("total_amount"));

                System.out.println(
                        "Status : "
                                + rs.getString("booking_status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewMyBookings(int userId) {

        String query =
                "SELECT * FROM bookings WHERE user_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(query)
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("---------------------");

                System.out.println(
                        "Booking ID : "
                                + rs.getInt("booking_id"));

                System.out.println(
                        "Show ID : "
                                + rs.getInt("show_id"));

                System.out.println(
                        "Seats Booked : "
                                + rs.getInt("seats_booked"));

                System.out.println(
                        "Total Amount : ₹"
                                + rs.getDouble("total_amount"));

                System.out.println(
                        "Status : "
                                + rs.getString("booking_status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public boolean cancelBooking(int bookingId) {

        try (
                Connection con = DBConnection.getConnection()
        ) {

            String bookingQuery =
                    "SELECT show_id, seats_booked, booking_status FROM bookings WHERE booking_id=?";

            PreparedStatement ps1 =
                    con.prepareStatement(bookingQuery);

            ps1.setInt(1, bookingId);

            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {

                System.out.println("Booking not found!");
                return false;
            }

            int showId = rs.getInt("show_id");
            int seatsBooked = rs.getInt("seats_booked");
            String status = rs.getString("booking_status");

            if(status.equalsIgnoreCase("CANCELLED")) {

                System.out.println("Booking already cancelled!");
                return false;
            }

            String showQuery =
                    "SELECT available_seats FROM shows WHERE show_id=?";

            PreparedStatement ps2 =
                    con.prepareStatement(showQuery);

            ps2.setInt(1, showId);

            ResultSet rs2 = ps2.executeQuery();

            rs2.next();

            int availableSeats =
                    rs2.getInt("available_seats");

            String updateShow =
                    "UPDATE shows SET available_seats=? WHERE show_id=?";

            PreparedStatement ps3 =
                    con.prepareStatement(updateShow);

            ps3.setInt(
                    1,
                    availableSeats + seatsBooked
            );

            ps3.setInt(2, showId);

            ps3.executeUpdate();

            String updateBooking =
                    "UPDATE bookings SET booking_status='CANCELLED' WHERE booking_id=?";

            PreparedStatement ps4 =
                    con.prepareStatement(updateBooking);

            ps4.setInt(1, bookingId);

            ps4.executeUpdate();

            System.out.println("Booking Cancelled Successfully!");

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}