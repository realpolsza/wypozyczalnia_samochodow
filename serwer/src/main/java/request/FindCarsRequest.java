package request;

import java.io.Serializable;

/**
 * Obiekt żądania służący do wyszukiwania samochodów w bazie danych na podstawie frazy tekstowej.
 * <p>
 * Klasa ta jest przesyłana z klienta do serwera, gdy użytkownik korzysta z wyszukiwarki.
 * Pole {@code like} zawiera ciąg znaków wpisany przez użytkownika, który
 * jest wykorzystywany w zapytaniu SQL (w klauzuli LIKE) do filtrowania aut
 * po marce lub modelu.
 * </p>
 */
public class FindCarsRequest implements Serializable {

    /** Fraza wyszukiwaniawpisana przez użytkownika. */
    private String like;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowe żądanie wyszukiwania aut.
     *
     * @param like Ciąg znaków, według którego ma zostać przefiltrowana flota pojazdów.
     */
    public FindCarsRequest(String like) {
        this.like = like;
    }

    public String getLike() {
        return like;
    }
}