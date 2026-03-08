package request;

import model.Rent;

import java.io.Serializable;
import java.util.List;

/**
 * Odpowiedź zawierająca wypożyczenia (obiekty Rent) dla użytkownika.
 */
public class GetUserRentalsResponse implements Serializable {
    private static final long serialVersionUID = 1L;
    private final boolean success;
    private final String message;
    /** Lista transakcji wypożyczeń. */
    private final List<Rent> rentals;

    public GetUserRentalsResponse(boolean success, String message, List<Rent> rentals) {
        this.success = success;
        this.message = message;
        this.rentals = rentals;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public List<Rent> getRentals() {
        return rentals;
    }
}