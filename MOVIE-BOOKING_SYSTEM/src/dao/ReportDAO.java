
package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReportDAO {

    public void viewReports() {

        try (
                Connection con = DBConnection.getConnection()
        ) {

            System.out.println("\n===== ADMIN REPORTS =====");

            printCount(con,
                    "SELECT COUNT(*) FROM movies",
                    "Total Movies");

            printCount(con,
                    "SELECT COUNT(*) FROM theatres",
                    "Total Theatres");

            printCount(con,
                    "SELECT COUNT(*) FROM shows",
                    "Total Shows");

            printCount(con,
                    "SELECT COUNT(*) FROM bookings",
                    "Total Bookings");

            printCount(con,
                    "SELECT COUNT(*) FROM bookings WHERE booking_status='CONFIRMED'",
                    "Confirmed");

            printCount(con,
                    "SELECT COUNT(*) FROM bookings WHERE booking_status='CANCELLED'",
                    "Cancelled");

            String revenueQuery =
                    "SELECT SUM(total_amount) FROM bookings WHERE booking_status='CONFIRMED'";

            PreparedStatement ps =
                    con.prepareStatement(revenueQuery);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println(
                        "Revenue Generated : ₹"
                                + rs.getDouble(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void printCount(Connection con,
                            String query,
                            String label) throws Exception {

        PreparedStatement ps =
                con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            System.out.println(
                    label + " : " + rs.getInt(1));
        }
    }
}