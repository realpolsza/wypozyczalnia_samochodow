package request;

import model.QaN;

import java.io.Serializable;
import java.util.List;

/**
 * Odpowiedź zawierająca listę obiektów FAQ.
 * <p>
 * Stanowi odpowiedź na {@link GetFAQRequest}.
 * </p>
 */
public class GetFAQResponse implements Serializable {
    /** Lista pytań i odpowiedzi. */
    private List<QaN> faqList;
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy odpowiedź z listą FAQ.
     * @param faqList Lista obiektów {@link QaN}.
     */
    public GetFAQResponse(List<QaN> faqList) {
        this.faqList = faqList;
    }

    public List<QaN> getFaqList() {
        return faqList;
    }
}