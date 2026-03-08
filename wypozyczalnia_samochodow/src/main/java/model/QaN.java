package model;

import java.io.Serializable;

/**
 * Klasa modelu reprezentująca pojedynczy wpis w sekcji FAQ (Pytania i Odpowiedzi).
 * <p>
 * Obiekt tej klasy przechowuje parę: pytanie oraz przypisaną do niego odpowiedź,
 * wraz z unikalnym identyfikatorem z bazy danych.
 * </p>
 * Implementuje interfejs {@link Serializable}, co pozwala na przesyłanie danych o wypożyczeniach
 * pomiędzy serwerem a klientem.
 */
public class QaN implements Serializable {

    /** Wersja serializacji dla zapewnienia kompatybilności klas. */
    private static final long serialVersionUID = 1L;

    /** Unikalny identyfikator wpisu w bazie danych. */
    private int id;

    /** Treść zadawanego pytania. */
    private String question;

    /** Treść odpowiedzi na pytanie. */
    private String answer;

    /**
     * Konstruktor tworzący obiekt z pełnymi danymi.
     *
     * @param id       Unikalne ID wpisu.
     * @param question Treść pytania.
     * @param answer   Treść odpowiedzi.
     */
    public QaN(int id, String question, String answer) {
        this.id = id;
        this.question = question;
        this.answer = answer;
    }

    /**
     * Konstruktor tworzący nowy obiekt bez ID.
     * Używany podczas tworzenia nowego wpisu FAQ, zanim zostanie on zapisany w bazie danych
     * (gdzie ID zostanie nadane automatycznie).
     *
     * @param question Treść pytania.
     * @param answer   Treść odpowiedzi.
     */
    public QaN(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    /**
     * Pobiera identyfikator wpisu.
     *
     * @return ID wpisu.
     */
    public int getId() { return id; }

    /**
     * Ustawia identyfikator wpisu.
     *
     * @param id Nowe ID.
     */
    public void setId(int id) { this.id = id; }

    /**
     * Pobiera treść pytania.
     *
     * @return Treść pytania.
     */
    public String getQuestion() { return question; }

    /**
     * Ustawia treść pytania.
     *
     * @param question Nowa treść pytania.
     */
    public void setQuestion(String question) { this.question = question; }

    /**
     * Pobiera treść odpowiedzi.
     *
     * @return Treść odpowiedzi.
     */
    public String getAnswer() { return answer; }

    /**
     * Ustawia treść odpowiedzi.
     *
     * @param answer Nowa treść odpowiedzi.
     */
    public void setAnswer(String answer) { this.answer = answer; }

}