package request;

import model.Rent;

import java.io.Serializable;
import java.util.List;

/**
 * Obiekt odpowiedzi zawierający pełną historię wszystkich wypożyczeń w systemie.
 * <p>
 * Przesyłany z serwera do klienta w odpowiedzi na
 * żądanie {@link GetAllRentalsRequest}.
 * </p>
 */
public class GetAllRentalsResponse implements Serializable {
    /** Flaga sukcesu operacji pobierania danych. */
    private boolean success;

    /** Lista wszystkich wypożyczeń. */
    private List<Rent> rentals;

    /**
     * Tworzy odpowiedź z listą wypożyczeń.
     *
     * @param success Czy pobieranie się powiodło.
     * @param rentals Lista obiektów {@link Rent}.
     */
    public GetAllRentalsResponse(boolean success, List<Rent> rentals) {
        this.success = success;
        this.rentals = rentals;
    }

    /** @return true, jeśli operacja zakończyła się sukcesem. */
    public boolean isSuccess() { return success; }

    /** @return Lista wypożyczeń. */
    public List<Rent> getRentals() { return rentals; }
}