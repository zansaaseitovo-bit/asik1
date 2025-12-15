public class CinemaTicketBookingSystem {
    public static void main(String[] args) {
        // Create instances of classes
        Movie movie1 = new Movie("Inception", "Sci-Fi", 148);
        Movie movie2 = new Movie("The Matrix", "Action", 136);

        Viewer viewer1 = new Viewer("John Doe", 25);
        Viewer viewer2 = new Viewer("Jane Smith", 30);

        Cinema cinema = new Cinema("Cineplex", "Downtown");

        // Display details of movie, viewer, and cinema
        cinema.showMovieDetails(movie1);
        cinema.showMovieDetails(movie2);

        viewer1.displayDetails();
        viewer2.displayDetails();

        // Compare movie titles
        if (movie1.getTitle().equals(movie2.getTitle())) {
            System.out.println("The movies have the same title.");
        } else {
            System.out.println("The movies have different titles.");
        }
    }
}
