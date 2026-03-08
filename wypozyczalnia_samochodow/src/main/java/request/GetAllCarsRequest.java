package request;

import java.io.Serializable;

/**
 * Obiekt żądania służący do pobrania pełnej listy samochodów dostępnych w systemie.
 * <p>
 * Klasa ta jest przesyłana z klienta do serwera.
 * W przeciwieństwie do {@link FindCarsRequest}, to żądanie nie zawiera żadnych filtrów
 * ani parametrów wyszukiwania – pobiera wszystkie rekordy.
 * </p>
 */
public class GetAllCarsRequest implements Serializable {

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowe żądanie pobrania całej floty pojazdów.
     */
    public GetAllCarsRequest() {
    }
}