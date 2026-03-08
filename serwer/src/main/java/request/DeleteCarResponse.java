package request;

import java.io.Serializable;

/**
 * Obiekt odpowiedzi serwera na żądanie usunięcia samochodu z floty.
 * <p>
 * Klasa ta jest przesyłana z serwera do klienta po przetworzeniu {@link DeleteCarRequest}.
 * Informuje, czy operacja usuwania rekordu z bazy danych zakończyła się powodzeniem.
 * </p>
 */
public class DeleteCarResponse implements Serializable {

    /** Flaga określająca wynik operacji. */
    private boolean success;

    /** Komunikat zwrotny opisujący rezultat. */
    private String message;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowy obiekt odpowiedzi na próbę usunięcia samochodu.
     *
     * @param success Wynik operacji.
     * @param message Szczegółowy komunikat.
     */
    public DeleteCarResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    /**
     * Sprawdza, czy samochód został pomyślnie usunięty.
     *
     * @return true, jeśli operacja zakończyła się sukcesem.
     */
    public boolean isSuccess() { return success; }

    /**
     * Pobiera treść komunikatu zwrotnego od serwera.
     *
     * @return Tekst komunikatu.
     */
    public String getMessage() { return message; }
}