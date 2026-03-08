package request;

import model.QaN;

import java.io.Serializable;

/**
 * Żądanie aktualizacji treści wpisu FAQ.
 */
public class UpdateFaqRequest implements Serializable {
    /** Zmodyfikowany obiekt FAQ. */
    private QaN faq;

    public UpdateFaqRequest(QaN faq) { this.faq = faq; }
    public QaN getFaq() { return faq; }
}