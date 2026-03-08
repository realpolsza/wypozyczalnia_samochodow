package repository;

import database.Database;
import model.QaN;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repozytorium odpowiedzialne za operacje na tabeli 'faq' (Pytania i Odpowiedzi).
 * <p>
 * Umożliwia pobieranie listy pytań, dodawanie nowych, edycję oraz usuwanie.
 * Wyjątki SQL są tutaj przechwytywane i logowane (printStacktrace), a metody zwracają
 * status operacji lub puste listy w przypadku błędu.
 * </p>
 */
public class FaqRepository {

    /**
     * Pobiera wszystkie pary pytanie-odpowiedź z bazy danych.
     *
     * @return Lista obiektów {@link QaN}. W przypadku błędu zwraca pustą listę.
     */
    public List<QaN> findAll() throws SQLException {
        List<QaN> faqList = new ArrayList<>();
        String sql = "SELECT * FROM faq";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                QaN question = new QaN(
                        rs.getInt("id"),
                        rs.getString("questions"),
                        rs.getString("answers")
                );
                faqList.add(question);
            }
        }
        return faqList;
    }

    /**
     * Zapisuje nowe pytanie w bazie danych.
     *
     * @param qan Obiekt {@link QaN} zawierający treść pytania i odpowiedzi.
     * @return true, jeśli operacja zakończyła się sukcesem.
     */
    public boolean save(QaN qan) throws SQLException {
        String sql = "INSERT INTO faq (questions, answers) VALUES (?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, qan.getQuestion());
            stmt.setString(2, qan.getAnswer());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Aktualizuje treść istniejącego pytania lub odpowiedzi.
     *
     * @param qan Obiekt {@link QaN} z nowymi danymi i ustawionym ID rekordu do edycji.
     * @return true, jeśli rekord został zaktualizowany.
     */
    public boolean update(QaN qan) throws SQLException {
        String sql = "UPDATE faq SET questions = ?, answers = ? WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, qan.getQuestion());
            stmt.setString(2, qan.getAnswer());
            stmt.setInt(3, qan.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Usuwa wpis FAQ o podanym identyfikatorze.
     *
     * @param id ID pytania do usunięcia.
     * @return true, jeśli rekord został usunięty.
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM faq WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}