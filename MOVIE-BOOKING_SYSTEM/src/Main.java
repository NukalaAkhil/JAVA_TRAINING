import dao.BookingDAO;
import model.Booking;
import dao.MovieDAO;
import dao.UserDAO;
import model.Movie;
import model.User;
import dao.TheatreDAO;
import model.Theatre;
import dao.ShowDAO;
import model.Show;
import java.util.Scanner;
import dao.ReportDAO;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO dao = new UserDAO();

        while (true) {

            System.out.println("\n===== MOVIE BOOKING SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    User user = new User(name, email, password);

                    if (dao.registerUser(user))
                        System.out.println("Registration Successful!");
                    else
                        System.out.println("Registration Failed!");

                    break;

                case 2:

                    System.out.print("Email: ");
                    email = sc.nextLine();

                    System.out.print("Password: ");
                    password = sc.nextLine();

                    if (email.equals("admin")
                            && password.equals("admin123")) {

                        System.out.println("Admin Login Successful!");
                        adminMenu(sc);

                    } else if (dao.loginUser(email, password)) {

                        System.out.println("User Login Successful!");

                        int userId = dao.getUserId(email);

                        userMenu(sc, userId);

                    } else {

                        System.out.println("Invalid Credentials!");
                    }

                    break;

                case 3:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void adminMenu(Scanner sc) {

        TheatreDAO theatreDAO = new TheatreDAO();
        MovieDAO movieDAO = new MovieDAO();
        ShowDAO showDAO = new ShowDAO();
        ReportDAO reportDAO = new ReportDAO();

        while (true) {

            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Movie");
            System.out.println("2. View Movies");
            System.out.println("3. Search Movie");
            System.out.println("4. Update Movie");
            System.out.println("5. Delete Movie");
            System.out.println("6. Add Theatre");
            System.out.println("7. View Theatres");
            System.out.println("8. Update Theatre");
            System.out.println("9. Delete Theatre");
            System.out.println("10. Add Show");
            System.out.println("11. View Shows");
            System.out.println("12. Update Show");
            System.out.println("13. Delete Show");
            System.out.println("14. View Reports");
            System.out.println("15. Logout");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Movie Name: ");
                    String movieName = sc.nextLine();

                    System.out.print("Language: ");
                    String language = sc.nextLine();

                    System.out.print("Duration: ");
                    int duration = sc.nextInt();

                    System.out.print("Rating: ");
                    double rating = sc.nextDouble();
                    if(rating < 0 || rating > 10) {
                        System.out.println("Rating must be between 0 and 10!");
                        sc.nextLine();
                        break;
                    }
                    sc.nextLine();

                    Movie movie =
                            new Movie(
                                    movieName,
                                    language,
                                    duration,
                                    rating
                            );

                    if (movieDAO.addMovie(movie))
                        System.out.println("Movie Added!");
                    else
                        System.out.println("Failed!");

                    break;

                case 2:

                    movieDAO.viewMovies();
                    break;

                case 3:

                    System.out.print("Enter Movie Name: ");
                    String keyword = sc.nextLine();

                    movieDAO.searchMovie(keyword);

                    break;

                case 4:

                    movieDAO.viewMovies();

                    System.out.print("Enter Movie ID: ");
                    int movieId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Movie Name: ");
                    String newName = sc.nextLine();

                    System.out.print("New Language: ");
                    String newLanguage = sc.nextLine();

                    System.out.print("New Duration: ");
                    int newDuration = sc.nextInt();

                    System.out.print("New Rating: ");
                    double newRating = sc.nextDouble();
                    sc.nextLine();

                    Movie updatedMovie = new Movie();

                    updatedMovie.setMovieId(movieId);
                    updatedMovie.setMovieName(newName);
                    updatedMovie.setLanguage(newLanguage);
                    updatedMovie.setDuration(newDuration);
                    updatedMovie.setRating(newRating);

                    if(movieDAO.updateMovie(updatedMovie))
                        System.out.println("Movie Updated Successfully!");
                    else
                        System.out.println("Movie Not Found!");

                    break;

                case 5:

                    movieDAO.viewMovies();

                    System.out.print("Enter Movie ID to Delete: ");
                    int deleteMovieId = sc.nextInt();
                    sc.nextLine();

                    if(movieDAO.deleteMovie(deleteMovieId))
                        System.out.println("Movie Deleted Successfully!");
                    else
                        System.out.println("Movie Not Found!");

                    break;

                case 6:

                    System.out.print("Theatre Name: ");
                    String theatreName = sc.nextLine();

                    System.out.print("City: ");
                    String city = sc.nextLine();

                    Theatre theatre =
                            new Theatre(theatreName, city);

                    if(theatreDAO.addTheatre(theatre))
                        System.out.println("Theatre Added!");
                    else
                        System.out.println("Failed!");

                    break;

                case 7:

                    theatreDAO.viewTheatres();
                    break;

                case 8:

                    theatreDAO.viewTheatres();

                    System.out.print("Enter Theatre ID: ");
                    int theatreId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Theatre Name: ");
                    String newTheatreName = sc.nextLine();

                    System.out.print("New City: ");
                    String newCity = sc.nextLine();

                    Theatre updatedTheatre = new Theatre();

                    updatedTheatre.setTheatreId(theatreId);
                    updatedTheatre.setTheatreName(newTheatreName);
                    updatedTheatre.setCity(newCity);

                    if(theatreDAO.updateTheatre(updatedTheatre))
                        System.out.println("Theatre Updated Successfully!");
                    else
                        System.out.println("Theatre Not Found!");

                    break;

                case 9:

                    theatreDAO.viewTheatres();

                    System.out.print("Enter Theatre ID to Delete: ");
                    int deleteTheatreId = sc.nextInt();
                    sc.nextLine();

                    if(theatreDAO.deleteTheatre(deleteTheatreId))
                        System.out.println("Theatre Deleted Successfully!");
                    else
                        System.out.println("Theatre Not Found!");

                    break;

                case 10:

                    movieDAO.viewMovies();

                    System.out.print("Enter Movie ID: ");
                    int movieid = sc.nextInt();

                    theatreDAO.viewTheatres();

                    System.out.print("Enter Theatre ID: ");
                    int selectedTheatreId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Show Time: ");
                    String showTime = sc.nextLine();

                    System.out.print("Available Seats: ");
                    int seats = sc.nextInt();
                    if(seats <= 0) {
                        System.out.println("Available seats must be greater than 0!");
                        sc.nextLine();
                        break;
                    }

                    System.out.print("Ticket Price: ");
                    double price = sc.nextDouble();
                    if(price <= 0) {
                        System.out.println("Ticket price must be greater than 0!");
                        sc.nextLine();
                        break;
                    }

                    sc.nextLine();

                    Show show =
                            new Show(
                                    movieid,
                                    selectedTheatreId,
                                    showTime,
                                    seats,
                                    price
                            );

                    if(showDAO.addShow(show))
                        System.out.println("Show Added!");
                    else
                        System.out.println("Failed!");

                    break;

                case 11:

                    showDAO.viewShows();
                    break;

                case 12:

                    showDAO.viewShows();

                    System.out.print("Enter Show ID: ");
                    int showId = sc.nextInt();

                    movieDAO.viewMovies();

                    System.out.print("Enter New Movie ID: ");
                    int newMovieId = sc.nextInt();

                    theatreDAO.viewTheatres();

                    System.out.print("Enter New Theatre ID: ");
                    int NewTheatreId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("New Show Time: ");
                    String newShowTime = sc.nextLine();

                    System.out.print("New Available Seats: ");
                    int newSeats = sc.nextInt();
                    if(newSeats <= 0) {
                        System.out.println("Available seats must be greater than 0!");
                        sc.nextLine();
                        break;
                    }

                    System.out.print("New Ticket Price: ");
                    double newPrice = sc.nextDouble();
                    if(newPrice <= 0) {
                        System.out.println("Ticket price must be greater than 0!");
                        sc.nextLine();
                        break;
                    }

                    sc.nextLine();

                    Show updatedShow = new Show();

                    updatedShow.setShowId(showId);

                    updatedShow.setMovieId(newMovieId);
                    updatedShow.setTheatreId(NewTheatreId);
                    updatedShow.setShowTime(newShowTime);
                    updatedShow.setAvailableSeats(newSeats);
                    updatedShow.setTicketPrice(newPrice);

                    if(showDAO.updateShow(updatedShow))
                        System.out.println("Show Updated Successfully!");
                    else
                        System.out.println("Show Not Found!");

                    break;

                case 13:

                    showDAO.viewShows();

                    System.out.print("Enter Show ID to Delete: ");
                    int deleteShowId = sc.nextInt();
                    sc.nextLine();

                    if(showDAO.deleteShow(deleteShowId))
                        System.out.println("Show Deleted Successfully!");
                    else
                        System.out.println("Show Not Found!");

                    break;

                case 14:

                    reportDAO.viewReports();
                    break;

                case 15:

                    return;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void userMenu(Scanner sc, int userId) {

        MovieDAO movieDAO = new MovieDAO();
        ShowDAO showDAO = new ShowDAO();
        BookingDAO bookingDAO = new BookingDAO();

        while(true) {

            System.out.println("\n===== USER MENU =====");
            System.out.println("1. View Movies");
            System.out.println("2. View Shows");
            System.out.println("3. Search Shows By City");
            System.out.println("4. Book Ticket");
            System.out.println("5. My Bookings");
            System.out.println("6. Cancel Booking");
            System.out.println("7. Logout");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    movieDAO.viewMovies();
                    break;

                case 2:

                    showDAO.viewShows();
                    break;
                case 3:

                    System.out.print("Enter City: ");
                    String city = sc.nextLine();

                    showDAO.searchShowsByCity(city);

                    break;

                case 4:

                    showDAO.viewShows();

                    System.out.print("Enter Show ID: ");
                    int showId = sc.nextInt();

                    System.out.print("Number of Tickets: ");
                    int tickets = sc.nextInt();

                    if(tickets <= 0) {
                        System.out.println("Invalid ticket count!");
                        sc.nextLine();
                        break;
                    }

                    sc.nextLine();

                    Booking booking =
                            new Booking(
                                    userId,
                                    showId,
                                    tickets,
                                    0,
                                    "CONFIRMED"
                            );

                    bookingDAO.bookTicket(booking);

                    break;

                case 5:

                    bookingDAO.viewMyBookings(userId);
                    break;

                case 6:

                    bookingDAO.viewMyBookings(userId);

                    System.out.print("Enter Booking ID to Cancel: ");
                    int bookingId = sc.nextInt();

                    bookingDAO.cancelBooking(bookingId);

                    break;

                case 7:

                    return;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}