package request;

import java.io.Serializable;

/**
 * Obiekt żądania służący do usunięcia (anulowania) wypożyczenia z systemu.
 * <p>
 * Klasa ta jest przesyłana z klienta do serwera,
 * aby trwale usunąć rekord rezerwacji z bazy danych na podstawie jego identyfikatora ID.
 * </p>
 */
public class DeleteRentalRequest implements Serializable {

    /** Unikalny identyfikator numeryczny wypożyczenia, które ma zostać usunięte. */
    private int rentId;

    /**
     * Tworzy nowe żądanie usunięcia konkretnego wypożyczenia.
     *
     * @param rentId Identyfikator (klucz główny) wypożyczenia w bazie danych.
     */
    public DeleteRentalRequest(int rentId) { this.rentId = rentId; }

    /**
     * Pobiera identyfikator wypożyczenia przekazany w żądaniu.
     *
     * @return ID wypożyczenia.
     */
    public int getRentId() { return rentId; }
}