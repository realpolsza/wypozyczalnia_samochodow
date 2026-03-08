package request;

import model.Car;

import java.io.Serializable;
import java.util.List;

/**
 * Obiekt odpowiedzi serwera zawierający pełną listę samochodów z bazy danych.
 * <p>
 * Klasa ta jest przesyłana z serwera do klienta jako odpowiedź na żądanie {@link GetAllCarsRequest}.
 * Przenosi listę obiektów {@link Car}, która jest następnie wyświetlana w widoku floty.
 * </p>
 */
public class GetAllCarsResponse implements Serializable {

    /** Flaga określająca sukces operacji. */
    private boolean success;

    /** Komunikat zwrotny od serwera. */
    private String message;

    /** Lista wszystkich samochodów pobranych z bazy danych. */
    private List<Car> cars;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowy obiekt odpowiedzi z pełną flotą pojazdów.
     *
     * @param success Wynik operacji pobierania danych.
     * @param message Komunikat informacyjny.
     * @param cars Lista wszystkich dostępnych samochodów.
     */
    public GetAllCarsResponse(boolean success, String message, List<Car> cars) {
        this.success = success;
        this.message = message;
        this.cars = cars;
    }

    /**
     * Sprawdza, czy operacja pobierania zakończyła się sukcesem.
     *
     * @return true, jeśli dane zostały poprawnie pobrane.
     */
    public boolean isSuccess() { return success; }

    /**
     * Pobiera treść komunikatu zwrotnego.
     *
     * @return Tekst komunikatu.
     */
    public String getMessage() { return message; }

    /**
     * Pobiera listę samochodów przesłaną przez serwer.
     *
     * @return Lista obiektów {@link Car}.
     */
    public List<Car> getCars() { return cars; }
}