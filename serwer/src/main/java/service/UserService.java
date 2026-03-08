package service;

import model.User;
import repository.UserRepository;

import java.sql.SQLException;
import java.util.List;

/**
 * Serwis zarządzający użytkownikami systemu.
 * <p>
 * Odpowiada za rejestrację, walidację danych osobowych
 * oraz sprawdzanie unikalności adresu e-mail w bazie danych.
 * </p>
 */
public class UserService {

    private final UserRepository userRepository;

    public UserService() {
        this.userRepository = new UserRepository();
    }

    /**
     * Pobiera listę wszystkich użytkowników.
     * @return Lista użytkowników.
     */
    public List<User> getAllUsers() throws SQLException {
        return userRepository.findAll();
    }

    /**
     * Znajduje użytkownika po adresie email.
     * @param email Email do wyszukania.
     * @return Obiekt User lub null.
     */
    public User getUserByEmail(String email) throws SQLException {
        if (email == null || email.trim().isEmpty()) {
            return null;
        }
        return userRepository.findByEmail(email);
    }

    /**
     * Rejestruje nowego użytkownika.
     * <p>
     * Przed zapisem wykonywana jest:
     * <ol>
     * <li>Walidacja formatu danych (wymagane pola, znak '@' w emailu, długość hasła).</li>
     * <li>Sprawdzenie unikalności emaila - czy użytkownik już istnieje.</li>
     * </ol>
     * </p>
     *
     * @param user Nowy użytkownik.
     * @return true, jeśli rejestracja przebiegła pomyślnie.
     */
    public boolean saveUser(User user) throws SQLException {
        //Walidacja danych (czy email ma @, czy hasło jest wystarczająco długie)
        if (!validateUser(user)) {
            return false;
        }

        //Sprawdzenie czy email jest unikalny
        if (userRepository.findByEmail(user.getEmail()) != null) {
            System.err.println("Błąd: Użytkownik o takim emailu już istnieje.");
            return false;
        }

        return userRepository.save(user);
    }

    /**
     * Aktualizuje dane użytkownika.
     *
     * @param user Użytkownik ze zaktualizowanymi danymi.
     * @return true, jeśli aktualizacja się powiodła.
     */
    public boolean updateUser(User user) throws SQLException {
        //Walidacja danych
        if (!validateUser(user)) {
            System.err.println("Błąd walidacji podczas aktualizacji użytkownika.");
            return false;
        }

        if (user.getId() <= 0) {
            System.err.println("Błąd: Nieprawidłowe ID użytkownika.");
            return false;
        }
        return userRepository.update(user);
    }

    /**
     * Usuwa użytkownika z systemu.
     * @param user Użytkownik do usunięcia.
     * @return true, jeśli usunięto.
     */
    public boolean deleteUser(User user) throws SQLException {
        if (user == null || user.getId() <= 0) {
            System.err.println("Błąd: Nieprawidłowy użytkownik do usunięcia.");
            return false;
        }
        return userRepository.delete(user.getId());
    }

    /**
     * Prywatna metoda walidująca dane użytkownika.
     * <p>
     * Sprawdza obecność znaku '@' w adresie email oraz minimalną długość hasła.
     * </p>
     *
     * @param user Użytkownik do sprawdzenia.
     * @return true, jeśli dane są poprawne.
     */
    private boolean validateUser(User user){
        if (user == null) {
            System.err.println("Błąd: Obiekt User jest nullem.");
            return false;
        }
        if (isNullOrEmpty(user.getImie())) {
            System.err.println("Błąd: Imię jest wymagane.");
            return false;
        }
        if (isNullOrEmpty(user.getNazwisko())) {
            System.err.println("Błąd: Nazwisko jest wymagane.");
            return false;
        }

        if (isNullOrEmpty(user.getEmail()) || !user.getEmail().contains("@")) {
            System.err.println("Błąd serwera: Nieprawidłowy format emaila (brak @).");
            return false;
        }

        if (isNullOrEmpty(user.getPassword()) || user.getPassword().length() < 8) {
            System.err.println("Błąd: Hasło jest za krótkie (min 8 znaki).");
            return false;
        }
        return true;
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}