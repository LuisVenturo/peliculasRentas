package service;

import model.Customer;
import model.Movie;
import model.RentalItem;

import java.util.ArrayList;
import java.util.List;

public class MovieRentalSystem {
    private List<RentalItem> rentalItems;
    private List<Customer> customers;

    public MovieRentalSystem() {
        this.rentalItems = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    public void addItem(RentalItem item) {
        rentalItems.add(item);
    }

    public void registerCustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentMovieToCustomer(int movieID, int customerID) {
        Movie movieToRent = null;
        for (RentalItem item : rentalItems) {
            if (item instanceof Movie && item.getItemID() == movieID && item.isAvailable()) {
                movieToRent = (Movie) item;
                break;
            }
        }

        if (movieToRent == null) {
            System.out.println("Película no disponible o inexistente.");
            return;
        }

        for (Customer c : customers) {
            if (c.getCustomerID() == customerID) {
                c.rentMovie(movieToRent);
                movieToRent.setAvailable(false);
                System.out.println(" - " + c.getCustomerName() + " rentó " + movieToRent.getItemName());
                return;
            }
        }
        System.out.println("Cliente no encontrado.");
    }

    public void returnMovie(int movieID, int customerID) {
        for (Customer c : customers) {
            if (c.getCustomerID() == customerID) {
                for (Movie m : new ArrayList<>(c.getRentedMovies())) {
                    if (m.getItemID() == movieID) {
                        c.returnMovie(m);
                        m.setAvailable(true);
                        System.out.println("+++ " + c.getCustomerName() + " devolvió " + m.getItemName());
                        return;
                    }
                }
            }
        }
        System.out.println("No se encontró la película o el cliente.");
    }

    public void showAllItems() {
        System.out.println("\n++ Lista de ítems disponibles:");
        for (RentalItem item : rentalItems) {
            item.showDetails();
        }
    }

    public void showAllCustomers() {
        System.out.println("\n++ Lista de clientes registrados:");
        for (Customer c : customers) {
            c.showCustomerDetails();
        }
    }
}
