package request;

import java.io.Serializable;

/**
 * Obiekt żądania służący do usunięcia wpisu FAQ z bazy danych.
 * <p>
 * Klasa ta jest przesyłana z klienta do serwera.
 * Zawiera jedynie identyfikator pytania, które ma zostać
 * usunięte z systemu.
 * </p>
 */
public class DeleteFaqRequest implements Serializable {

    /** Unikalny identyfikator wpisu FAQ do usunięcia. */
    private int id;

    /**
     * Tworzy żądanie usunięcia konkretnego wpisu FAQ.
     *
     * @param id Identyfikator pytania w bazie danych.
     */
    public DeleteFaqRequest(int id) { this.id = id; }

    /**
     * Pobiera identyfikator wpisu przeznaczonego do usunięcia.
     *
     * @return ID wpisu FAQ.
     */
    public int getId() { return id; }
}