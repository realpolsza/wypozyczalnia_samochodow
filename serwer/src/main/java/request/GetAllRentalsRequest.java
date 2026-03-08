package request;
import java.io.Serializable;

/**
 * Obiekt żądania służący do pobrania pełnej listy wszystkich wypożyczeń.
 * <p>
 * Klasa ta jest przesyłana z klienta do serwera.
 * Nie wymaga żadnych parametrów, ponieważ jej celem jest pobranie kompletnego rejestru
 * wypożyczeń z bazy danych.
 * </p>
 */
public class GetAllRentalsRequest implements Serializable {

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;
}