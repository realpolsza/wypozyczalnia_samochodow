package repository;

import database.Database;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repozytorium odpowiedzialne za zarządzanie użytkownikami w tabeli 'users'.
 * <p>
 * Obsługuje rejestrację, logowanie, edycję profilu
 * oraz zarządzanie kontami przez administratora.
 * </p>
 */
public class UserRepository {

    /**
     * Pobiera listę wszystkich zarejestrowanych użytkowników.
     *
     * @return Lista obiektów {@link User}.
     */
    public List<User> findAll() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                users.add(mapUser(rs));
            }
        }
        return users;
    }

    /**
     * Wyszukuje użytkownika na podstawie adresu e-mail.
     * <p>
     * Metoda kluczowa dla procesu logowania i sprawdzania unikalności konta.
     * </p>
     *
     * @param email Adres email użytkownika.
     * @return Obiekt {@link User} jeśli znaleziono, w przeciwnym razie null.
     */
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email LIKE ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapUser(rs);
                }
            }
        }
        return null;
    }

    /**
     * Rejestruje nowego użytkownika w bazie danych.
     *
     * @param user Obiekt {@link User} z danymi do zapisu.
     * @return true, jeśli użytkownik został poprawnie dodany.
     */
    public boolean save(User user) throws SQLException {
        String sql = "INSERT INTO users (name, surname, email, password, is_admin) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getImie());
            stmt.setString(2, user.getNazwisko());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getPassword());
            stmt.setBoolean(5, user.getIsAdmin());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Aktualizuje dane istniejącego użytkownika (np. zmiana hasła).
     *
     * @param user Obiekt {@link User} ze zaktualizowanymi danymi.
     * @return true, jeśli aktualizacja przebiegła pomyślnie.
     */
    public boolean update(User user) throws SQLException {
        String sql = "UPDATE users SET name=?, surname=?, email=?, password=?, is_admin=? WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getImie());
            stmt.setString(2, user.getNazwisko());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getPassword());
            stmt.setBoolean(5, user.getIsAdmin());
            stmt.setInt(6, user.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Usuwa konto użytkownika z bazy.
     *
     * @param id ID użytkownika do usunięcia.
     * @return true, jeśli rekord został usunięty.
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;


        }
    }

    /**
     * Mapuje wynik zapytania SQL na obiekt User.
     *
     * @param rs ResultSet ustawiony na odpowiednim wierszu.
     * @return Obiekt {@link User}.
     * @throws SQLException Błąd odczytu danych.
     */
    private User mapUser(ResultSet rs) throws SQLException {
        User user = new User(
                rs.getString("name"),
                rs.getString("surname"),
                rs.getString("email"),
                rs.getString("password")
        );
        user.setID(rs.getInt("id"));
        user.setIsAdmin(rs.getBoolean("is_admin"));
        return user;
    }
}