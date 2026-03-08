package service;

import model.QaN;
import repository.FaqRepository;

import java.sql.SQLException;
import java.util.List;

/**
 * Serwis obsługujący sekcję FAQ (Pytania i Odpowiedzi).
 * <p>
 * Zapewnia podstawową walidację (niepuste pytania i odpowiedzi).
 * </p>
 */
public class FaqService {

    private final FaqRepository faqRepository;

    public FaqService() {
        this.faqRepository = new FaqRepository();
    }

    /**
     * Pobiera wszystkie pytania i odpowiedzi.
     * @return Lista obiektów {@link QaN}.
     */
    public List<QaN> getAllFAQ() throws SQLException {
        return faqRepository.findAll();
    }

    /**
     * Dodaje nowe pytanie do bazy.
     * @param qan Obiekt FAQ.
     * @return true, jeśli walidacja i zapis przebiegły pomyślnie.
     */
    public boolean addFAQ(QaN qan) throws SQLException {
        if (!validateQaN(qan)) {
            return false;
        }
        return faqRepository.save(qan);
    }

    /**
     * Aktualizuje istniejące pytanie.
     * @param qan Obiekt FAQ z ustawionym ID.
     * @return true, jeśli aktualizacja się powiodła.
     */
    public boolean updateFAQ(QaN qan) throws SQLException {
        if (!validateQaN(qan)) {
            return false;
        }
        if (qan.getId() <= 0) {
            System.err.println("Błąd walidacji: Nieprawidłowe ID przy edycji FAQ.");
            return false;
        }
        return faqRepository.update(qan);
    }

    /**
     * Usuwa pytanie o podanym ID.
     * @param id Identyfikator pytania.
     * @return true, jeśli usunięto rekord.
     */
    public boolean deleteFAQ(int id) throws SQLException {
        if (id <= 0) {
            System.err.println("Błąd walidacji: Nieprawidłowe ID do usunięcia.");
            return false;
        }
        return faqRepository.delete(id);
    }

    /**
     * Sprawdza poprawność obiektu FAQ.
     * <p>
     * Weryfikuje, czy obiekt nie jest nullem oraz czy pola pytania i odpowiedzi
     * zawierają treść (nie są puste ani null). W razie błędu loguje komunikat.
     * </p>
     *
     * @param qan Obiekt do walidacji.
     * @return true, jeśli dane są poprawne.
     */
    private boolean validateQaN(QaN qan) {
        if (qan == null) {
            System.err.println("Błąd walidacji: Obiekt FAQ jest nullem.");
            return false;
        }
        if (qan.getQuestion() == null || qan.getQuestion().trim().isEmpty()) {
            System.err.println("Błąd walidacji: Pytanie nie może być puste.");
            return false;
        }
        if (qan.getAnswer() == null || qan.getAnswer().trim().isEmpty()) {
            System.err.println("Błąd walidacji: Odpowiedź nie może być pusta.");
            return false;
        }
        return true;
    }
}