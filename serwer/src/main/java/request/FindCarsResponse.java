package request;

import model.Car;

import java.io.Serializable;
import java.util.List;

/**
 * Obiekt odpowiedzi serwera zawierający wyniki wyszukiwania samochodów.
 * <p>
 * Klasa ta jest przesyłana z serwera do klienta po przetworzeniu żądania wyszukiwania
 * (np. {@link FindCarsRequest}) lub żądania pobrania całej floty.
 * Głównym elementem tej odpowiedzi jest lista obiektów {@link Car}.
 * </p>
 */
public class FindCarsResponse implements Serializable {

    /** Lista samochodów spełniających kryteria wyszukiwania. */
    private List<Car> cars;

    /** Flaga określająca sukces operacji. */
    private boolean success;

    /** Komunikat zwrotny. */
    private String message;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowy obiekt odpowiedzi z listą samochodów.
     *
     * @param success Wynik operacji (true/false).
     * @param message Komunikat informacyjny.
     * @param cars Lista znalezionych samochodów.
     */
    public FindCarsResponse(boolean success, String message, List<Car> cars) {
        this.success = success;
        this.message = message;
        this.cars = cars;
    }

    /**
     * Pobiera listę samochodów zawartą w odpowiedzi.
     *
     * @return Lista obiektów {@link Car} lub null/pusta lista w przypadku braku wyników.
     */
    public List<Car> getCars() { return cars; }

    /**
     * Sprawdza, czy operacja wyszukiwania zakończyła się powodzeniem.
     *
     * @return true, jeśli dane zostały poprawnie pobrane z bazy.
     */
    public boolean isSuccess() { return success; }

    /**
     * Pobiera komunikat tekstowy od serwera.
     *
     * @return Treść komunikatu.
     */
    public String getMessage() { return message; }
}