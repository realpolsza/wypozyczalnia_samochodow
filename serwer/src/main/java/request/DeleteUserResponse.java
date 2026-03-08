package request;
import java.io.Serializable;

/**
 * Obiekt odpowiedzi serwera na żądanie usunięcia użytkownika.
 * <p>
 * Klasa ta jest przesyłana z serwera do klienta po przetworzeniu {@link DeleteUserRequest}.
 * Informuje, czy operacja usuwania konta użytkownika z bazy danych zakończyła się powodzeniem.
 * </p>
 */
public class DeleteUserResponse implements Serializable {

    /** Flaga określająca sukces operacji. */
    private boolean success;

    /** Komunikat zwrotny opisujący wynik. */
    private String message;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowy obiekt odpowiedzi na próbę usunięcia użytkownika.
     *
     * @param success Wynik operacji (true/false).
     * @param message Tekstowy komunikat opisujący wynik lub przyczynę błędu.
     */
    public DeleteUserResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    /**
     * Sprawdza, czy użytkownik został pomyślnie usunięty.
     *
     * @return true, jeśli operacja zakończyła się sukcesem.
     */
    public boolean isSuccess() { return success; }
}