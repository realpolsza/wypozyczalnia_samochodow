package request;

import model.Car;

import java.io.Serializable;
import java.util.List;

/**
 * Odpowiedź z listą samochodów, które są wypożyczone przez użytkownika.
 */
public class GetRentedCarsResponse implements Serializable {
    private boolean success;
    private String message;
    /** Lista wynajętych samochodów. */
    private List<Car> rentedCars;
    private static final long serialVersionUID = 1L;

    public GetRentedCarsResponse(boolean success, String message, List<Car> rentedCars) {
        this.success = success;
        this.message = message;
        this.rentedCars = rentedCars;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public List<Car> getRentedCars() { return rentedCars; }
}