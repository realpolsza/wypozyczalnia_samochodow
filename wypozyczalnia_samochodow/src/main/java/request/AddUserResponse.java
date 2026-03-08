package request;

import java.io.Serializable;

/**
 * Obiekt odpowiedzi serwera na żądanie dodania nowego użytkownika.
 * <p>
 * Klasa ta jest przesyłana z serwera do klienta po przetworzeniu {@link AddUserRequest}.
 * Informuje klienta czy proces tworzenia nowego konta
 * zakończył się powodzeniem.
 * </p>
 */
public class AddUserResponse implements Serializable {

    /** Flaga określająca sukces operacji. */
    private boolean success;

    /** Komunikat zwrotny. */
    private String message;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowy obiekt odpowiedzi na dodanie użytkownika.
     *
     * @param success Wynik operacji (true/false).
     * @param message Tekstowy komunikat opisujący wynik.
     */
    public AddUserResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    /**
     * Sprawdza, czy dodawanie użytkownika zakończyło się sukcesem.
     *
     * @return true, jeśli użytkownik został poprawnie zapisany w bazie danych.
     */
    public boolean isSuccess() { return success; }
}