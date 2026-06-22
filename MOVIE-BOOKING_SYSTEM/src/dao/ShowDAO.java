
package dao;

import model.Show;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;



public class ShowDAO {

    public boolean addShow(Show show) {

        String query =
                "INSERT INTO shows(movie_id,theatre_id,show_time,available_seats,ticket_price) VALUES(?,?,?,?,?)";

        try(
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ){

            ps.setInt(1, show.getMovieId());
            ps.setInt(2, show.getTheatreId());
            ps.setString(3, show.getShowTime());
            ps.setInt(4, show.getAvailableSeats());
            ps.setDouble(5, show.getTicketPrice());

            return ps.executeUpdate() > 0;

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }

    public void viewShows() {

        String query =
                "SELECT s.show_id, m.movie_name, t.theatre_name, t.city, " +
                        "s.show_time, s.available_seats, s.ticket_price " +
                        "FROM shows s " +
                        "JOIN movies m ON s.movie_id = m.movie_id " +
                        "JOIN theatres t ON s.theatre_id = t.theatre_id";

        try(
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
        ){

            while(rs.next()) {

                System.out.println("---------------------");

                System.out.println("Show ID : "
                        + rs.getInt("show_id"));

                System.out.println("Movie : "
                        + rs.getString("movie_name"));

                System.out.println("Theatre : "
                        + rs.getString("theatre_name"));

                System.out.println("City : "
                        + rs.getString("city"));

                System.out.println("Show Time : "
                        + rs.getString("show_time"));

                System.out.println("Available Seats : "
                        + rs.getInt("available_seats"));

                System.out.println("Ticket Price : ₹"
                        + rs.getDouble("ticket_price"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void searchShowsByCity(String city) {

        String query =
                "SELECT s.show_id, m.movie_name, t.theatre_name, " +
                        "t.city, s.show_time, s.available_seats, s.ticket_price " +
                        "FROM shows s " +
                        "JOIN movies m ON s.movie_id = m.movie_id " +
                        "JOIN theatres t ON s.theatre_id = t.theatre_id " +
                        "WHERE t.city LIKE ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, "%" + city + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("---------------------");

                System.out.println("Show ID : "
                        + rs.getInt("show_id"));

                System.out.println("Movie : "
                        + rs.getString("movie_name"));

                System.out.println("Theatre : "
                        + rs.getString("theatre_name"));

                System.out.println("City : "
                        + rs.getString("city"));

                System.out.println("Show Time : "
                        + rs.getString("show_time"));

                System.out.println("Available Seats : "
                        + rs.getInt("available_seats"));

                System.out.println("Ticket Price : ₹"
                        + rs.getDouble("ticket_price"));
            }

            if (!found) {
                System.out.println("No shows found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public boolean updateShow(Show show) {

        String query =
                "UPDATE shows SET movie_id=?, theatre_id=?, show_time=?, available_seats=?, ticket_price=? WHERE show_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, show.getMovieId());
            ps.setInt(2, show.getTheatreId());
            ps.setString(3, show.getShowTime());
            ps.setInt(4, show.getAvailableSeats());
            ps.setDouble(5, show.getTicketPrice());
            ps.setInt(6, show.getShowId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public boolean deleteShow(int showId) {

        String query =
                "DELETE FROM shows WHERE show_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, showId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}