import model.*;
import service.MovieRentalSystem;

public class Main {
    public static void main(String[] args) {
        MovieRentalSystem system = new MovieRentalSystem();

        // Crear películas
        Movie m1 = new Movie("Inception", 1, "Christopher Nolan", 148, "PG-13", "Sci-Fi");
        Movie m2 = new Movie("Titanic", 2, "James Cameron", 195, "PG-13", "Drama");
        Movie m3 = new Movie("The Dark Knight", 3, "Christopher Nolan", 152, "PG-13", "Action");

        // Agregar al sistema
        system.addItem(m1);
        system.addItem(m2);
        system.addItem(m3);

        // Registrar clientes
        Customer c1 = new Customer("Luis Venturo", 101);
        Customer c2 = new Customer("Ana Pérez", 102);

        system.registerCustomer(c1);
        system.registerCustomer(c2);

        // Mostrar datos iniciales
        system.showAllItems();
        system.showAllCustomers();

        // Rentar y devolver
        system.rentMovieToCustomer(1, 101);
        system.rentMovieToCustomer(2, 102);
        system.showAllCustomers();

        system.returnMovie(1, 101);
        system.showAllCustomers();

        // Mostrar estado final
        system.showAllItems();
    }
}
