package request;

import java.io.Serializable;

/**
 * Obiekt żądania służący do pobrania wszystkich dostępnych pytań i odpowiedzi (FAQ).
 * <p>
 * Klasa ta jest przesyłana z klienta do serwera w celu uzyskania pełnej listy
 * obiektów {@link model.QaN}. Ponieważ operacja ta nie wymaga żadnych filtrów
 * ani parametrów wejściowych, klasa nie posiada dodatkowych pól.
 * </p>
 */
public class GetAllFaqRequest implements Serializable {

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;
}