package model;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerName;
    private int customerID;
    private List<Movie> rentedMovies;

    public Customer(String customerName, int customerID) {
        this.customerName = customerName;
        this.customerID = customerID;
        this.rentedMovies = new ArrayList<>();
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getCustomerID() {
        return customerID;
    }

    public List<Movie> getRentedMovies() {
        return rentedMovies;
    }

    public void rentMovie(Movie movie) {
        rentedMovies.add(movie);
    }

    public void returnMovie(Movie movie) {
        rentedMovies.remove(movie);
    }

    public void showCustomerDetails() {
        System.out.println("👤 Cliente: " + customerName + " (ID: " + customerID + ")");
        System.out.println("   Películas rentadas:");
        if (rentedMovies.isEmpty()) {
            System.out.println("   Ninguna");
        } else {
            for (Movie movie : rentedMovies) {
                System.out.println("   - " + movie.getItemName());
            }
        }
    }
}
