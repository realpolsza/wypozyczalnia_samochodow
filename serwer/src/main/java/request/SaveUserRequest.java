package request;

import model.User;

import java.io.Serializable;

/**
 * Żądanie rejestracji nowego użytkownika w systemie.
 */
public class SaveUserRequest implements Serializable {
    /** Obiekt nowego użytkownika do zapisania. */
    private User user;
    private static final long serialVersionUID = 1L;

    public SaveUserRequest(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}