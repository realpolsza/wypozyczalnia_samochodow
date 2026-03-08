package request;

import model.User;

import java.io.Serializable;

/**
 * Żądanie aktualizacji danych użytkownika.
 */
public class UpdateUserRequest implements Serializable {
    /** Użytkownik z nowymi danymi. */
    private User user;
    private static final long serialVersionUID = 1L;

    public UpdateUserRequest(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}