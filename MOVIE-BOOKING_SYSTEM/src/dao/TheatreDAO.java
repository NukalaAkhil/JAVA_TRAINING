
package dao;

import model.Theatre;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TheatreDAO {

    public boolean addTheatre(Theatre theatre) {

        String query =
                "INSERT INTO theatres(theatre_name, city) VALUES(?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, theatre.getTheatreName());
            ps.setString(2, theatre.getCity());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public void viewTheatres() {

        String query = "SELECT * FROM theatres";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                System.out.println("---------------------");
                System.out.println("Theatre ID : "
                        + rs.getInt("theatre_id"));

                System.out.println("Theatre Name : "
                        + rs.getString("theatre_name"));

                System.out.println("City : "
                        + rs.getString("city"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public boolean updateTheatre(Theatre theatre) {

        String query =
                "UPDATE theatres SET theatre_name=?, city=? WHERE theatre_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, theatre.getTheatreName());
            ps.setString(2, theatre.getCity());
            ps.setInt(3, theatre.getTheatreId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public boolean deleteTheatre(int theatreId) {

        String query =
                "DELETE FROM theatres WHERE theatre_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, theatreId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}