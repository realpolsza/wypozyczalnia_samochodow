package request;
import java.io.Serializable;

/**
 * Obiekt odpowiedzi serwera na operacje związane z zarządzaniem sekcją FAQ.
 * <p>
 * Klasa ta jest uniwersalną odpowiedzią przesyłaną do klienta po wykonaniu
 * akcji takich jak dodanie nowego pytania lub usunięcie istniejącego.
 * Zawiera status operacji oraz komunikat informacyjny lub błąd.
 * </p>
 */
public class FaqResponse implements Serializable {

    /** Flaga określająca sukces operacji. */
    private boolean success;

    /** Komunikat tekstowy z informacją zwrotną dla użytkownika. */
    private String message;

    /**
     * Tworzy nowy obiekt odpowiedzi dla operacji FAQ.
     *
     * @param success Wynik operacji (true/false).
     * @param message Szczegółowy komunikat.
     */
    public FaqResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    /**
     * Sprawdza, czy operacja na bazie FAQ zakończyła się powodzeniem.
     *
     * @return true, jeśli akcja została wykonana poprawnie.
     */
    public boolean isSuccess() { return success; }

    /**
     * Pobiera treść komunikatu zwrotnego od serwera.
     *
     * @return Tekst komunikatu.
     */
    public String getMessage() { return message; }
}