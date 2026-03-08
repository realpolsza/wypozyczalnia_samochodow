package request;

import model.Car;

import java.io.Serializable;
import java.util.List;

/**
 * Odpowiedź serwera zawierająca listę dostępnych samochodów.
 * <p>
 * Stanowi odpowiedź na {@link GetAvailableCarsRequest}.
 * </p>
 */
public class GetAvailableCarsResponse implements Serializable {
    /** Lista dostępnych pojazdów. */
    private List<Car> cars;

    /** Flaga sukcesu operacji. */
    private boolean success;

    /** Komunikat informacyjny. */
    private String message;

    private static final long serialVersionUID = 1L;

    /**
     * Tworzy odpowiedź z listą dostępnych aut.
     *
     * @param success Wynik operacji.
     * @param message Komunikat.
     * @param cars    Lista obiektów {@link Car}.
     */
    public GetAvailableCarsResponse(boolean success, String message, List<Car> cars) {
        this.success = success;
        this.message = message;
        this.cars = cars;
    }

    public List<Car> getCars() { return cars; }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
}