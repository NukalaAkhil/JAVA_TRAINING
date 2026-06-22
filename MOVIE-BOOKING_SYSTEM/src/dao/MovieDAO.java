
package dao;

import model.Movie;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MovieDAO {

    public boolean addMovie(Movie movie) {

        String query =
                "INSERT INTO movies(movie_name,language,duration,rating) VALUES(?,?,?,?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, movie.getMovieName());
            ps.setString(2, movie.getLanguage());
            ps.setInt(3, movie.getDuration());
            ps.setDouble(4, movie.getRating());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public void viewMovies() {

        String query = "SELECT * FROM movies";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
        ) {

            while(rs.next()) {

                System.out.println("---------------------");

                System.out.println("Movie ID : "
                        + rs.getInt("movie_id"));

                System.out.println("Movie Name : "
                        + rs.getString("movie_name"));

                System.out.println("Language : "
                        + rs.getString("language"));

                System.out.println("Duration : "
                        + rs.getInt("duration"));

                System.out.println("Rating : "
                        + rs.getDouble("rating"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void searchMovie(String keyword) {

        String query =
                "SELECT * FROM movies WHERE movie_name LIKE ?";

        try(
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(query)
        ){

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while(rs.next()) {

                found = true;

                System.out.println("---------------------");

                System.out.println("Movie ID : "
                        + rs.getInt("movie_id"));

                System.out.println("Movie Name : "
                        + rs.getString("movie_name"));

                System.out.println("Language : "
                        + rs.getString("language"));

                System.out.println("Duration : "
                        + rs.getInt("duration"));

                System.out.println("Rating : "
                        + rs.getDouble("rating"));
            }

            if(!found) {
                System.out.println("Movie not found!");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public boolean updateMovie(Movie movie) {

        String query =
                "UPDATE movies SET movie_name=?, language=?, duration=?, rating=? WHERE movie_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, movie.getMovieName());
            ps.setString(2, movie.getLanguage());
            ps.setInt(3, movie.getDuration());
            ps.setDouble(4, movie.getRating());
            ps.setInt(5, movie.getMovieId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public boolean deleteMovie(int movieId) {

        String query =
                "DELETE FROM movies WHERE movie_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(query)
        ) {

            ps.setInt(1, movieId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}