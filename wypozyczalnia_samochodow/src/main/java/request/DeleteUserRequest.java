package request;

import model.User;

import java.io.Serializable;

/**
 * Obiekt żądania służący do usunięcia konta użytkownika z systemu.
 * <p>
 * Klasa ta jest przesyłana z klienta do serwera.
 * Zawiera obiekt {@link User}, który identyfikuje użytkownika przeznaczonego do usunięcia.
 * </p>
 */
public class DeleteUserRequest implements Serializable {

    /** Obiekt użytkownika, którego konto ma zostać usunięte z bazy danych. */
    private User user;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowe żądanie usunięcia wskazanego użytkownika.
     *
     * @param user Obiekt {@link User} do usunięcia.
     */
    public DeleteUserRequest(User user) { this.user = user; }

    /**
     * Pobiera obiekt użytkownika zawarty w żądaniu.
     *
     * @return Obiekt {@link User} przeznaczony do usunięcia.
     */
    public User getUser() { return user; }
}