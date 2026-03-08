package request;

import model.QaN;

import java.io.Serializable;

/**
 * Obiekt żądania służący do dodania nowego wpisu FAQ (pytania i odpowiedzi) do systemu.
 * <p>
 * Klasa ta jest przesyłana z klienta do serwera i zawiera obiekt {@link QaN},
 * który ma zostać zapisany w bazie danych.
 * </p>
 */
public class AddFaqRequest implements Serializable {

    /** Obiekt modelu zawierający treść pytania i odpowiedzi do dodania. */
    private QaN faq;

    /**
     * Konstruktor tworzący żądanie dodania nowego wpisu FAQ.
     *
     * @param faq Obiekt {@link QaN} wypełniony danymi (pytanie i odpowiedź).
     */
    public AddFaqRequest(QaN faq) { this.faq = faq; }

    /**
     * Pobiera obiekt FAQ zawarty w tym żądaniu.
     *
     * @return Obiekt {@link QaN} przeznaczony do zapisu w bazie.
     */
    public QaN getFaq() { return faq; }
}