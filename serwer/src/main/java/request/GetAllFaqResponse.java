package request;

import model.QaN;

import java.io.Serializable;
import java.util.List;

/**
 * Obiekt odpowiedzi serwera zawierający pełną listę pytań i odpowiedzi (FAQ).
 * <p>
 * Klasa ta jest przesyłana z serwera do klienta w odpowiedzi na żądanie {@link GetAllFaqRequest}.
 * Służy do przetransportowania listy obiektów {@link QaN}, które są następnie wyświetlane
 * w sekcji "FAQ" aplikacji.
 * </p>
 */
public class GetAllFaqResponse implements Serializable {

    /** Flaga określająca sukces operacji pobierania danych z bazy. */
    private boolean success;

    /** Lista obiektów zawierających pary pytanie-odpowiedź pobrane z serwera. */
    private List<QaN> faqList;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowy obiekt odpowiedzi z listą FAQ.
     *
     * @param success Wynik operacji (true, jeśli pobieranie się powiodło).
     * @param faqList Lista pytań i odpowiedzi (lub null/pusta lista w przypadku błędu).
     */
    public GetAllFaqResponse(boolean success, List<QaN> faqList) {
        this.success = success;
        this.faqList = faqList;
    }

    /**
     * Sprawdza, czy operacja pobierania FAQ zakończyła się sukcesem.
     *
     * @return true, jeśli dane zostały poprawnie przesłane.
     */
    public boolean isSuccess() { return success; }

    /**
     * Pobiera listę pytań i odpowiedzi zawartą w odpowiedzi.
     *
     * @return Lista obiektów {@link QaN}.
     */
    public List<QaN> getFaqList() { return faqList; }
}