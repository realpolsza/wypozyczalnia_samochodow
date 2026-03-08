package request;

import java.io.Serializable;

/**
 * Żądanie pobrania listy samochodów, które są aktualnie dostępne do wypożyczenia.
 * <p>
 * Samochody dostępne to takie, które nie posiadają aktywnych rezerwacji
 * w bieżącym terminie.
 * </p>
 */
public class GetAvailableCarsRequest implements Serializable {
    private static final long serialVersionUID = 1L;
}