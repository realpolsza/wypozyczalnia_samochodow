package request;

import java.io.Serializable;

/**
 * Obiekt odpowiedzi serwera na żądanie usunięcia wypożyczenia.
 * <p>
 * Klasa ta jest przesyłana z serwera do klienta po przetworzeniu {@link DeleteRentalRequest}.
 * Zawiera prostą informację logiczną (boolean) potwierdzającą, czy rekord wypożyczenia
 * został pomyślnie usunięty z bazy danych.
 * </p>
 */
public class DeleteRentalResponse implements Serializable {

    /** Flaga logiczna oznaczająca sukces operacji. */
    private boolean success;

    /**
     * Tworzy obiekt odpowiedzi informujący o wyniku usuwania.
     *
     * @param success true, jeśli operacja zakończyła się powodzeniem; false w przeciwnym razie.
     */
    public DeleteRentalResponse(boolean success) { this.success = success; }

    /**
     * Sprawdza, czy wypożyczenie zostało pomyślnie usunięte.
     *
     * @return true, jeśli rekord został usunięty z bazy danych.
     */
    public boolean isSuccess() { return success; }
}