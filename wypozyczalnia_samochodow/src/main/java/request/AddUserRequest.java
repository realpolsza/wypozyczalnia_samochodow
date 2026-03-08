package request;

import model.User;

import java.io.Serializable;

/**
 * Obiekt żądania służący do dodania nowego użytkownika do systemu.
 * <p>
 * Klasa ta jest wykorzystywana do przesłania
 * danych nowego konta użytkownika z klienta do serwera w celu jego utworzenia.
 * </p>
 */
public class AddUserRequest implements Serializable {

    /** Obiekt modelu zawierający dane nowego użytkownika (imię, nazwisko, email, hasło, rola). */
    private User user;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Konstruktor tworzący żądanie dodania użytkownika.
     *
     * @param user Obiekt {@link User} z danymi konta do utworzenia.
     */
    public AddUserRequest(User user) { this.user = user; }

    /**
     * Pobiera obiekt użytkownika zawarty w żądaniu.
     *
     * @return Obiekt {@link User}.
     */
    public User getUser() { return user; }
}