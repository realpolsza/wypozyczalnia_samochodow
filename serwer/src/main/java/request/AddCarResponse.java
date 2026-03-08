package request;

import java.io.Serializable;

/**
 * Obiekt reprezentujący odpowiedź serwera na żądanie dodania nowego samochodu.
 * <p>
 * Klasa ta jest wysyłana z serwera do klienta po przetworzeniu {@link AddCarRequest}.
 * Zawiera informację o tym, czy operacja wstawiania do bazy danych powiodła się,
 * oraz opcjonalny komunikat tekstowy.
 * </p>
 */
public class AddCarResponse implements Serializable {

    /** Flaga logiczna wskazująca, czy operacja dodawania samochodu zakończyła się sukcesem. */
    private boolean success;

    /** Komunikat tekstowy zawierający szczegóły operacji (np. potwierdzenie lub przyczynę błędu). */
    private String message;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowy obiekt odpowiedzi.
     *
     * @param success true, jeśli samochód został pomyślnie dodany; false w przeciwnym razie.
     * @param message Komunikat zwrotny dla użytkownika.
     */
    public AddCarResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    /**
     * Sprawdza, czy operacja zakończyła się powodzeniem.
     *
     * @return true, jeśli dodawanie się powiodło.
     */
    public boolean isSuccess() { return success; }

    /**
     * Pobiera treść komunikatu zwrotnego.
     *
     * @return Tekst komunikatu od serwera.
     */
    public String getMessage() { return message; }
}