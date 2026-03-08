package request;

import model.User;

import java.io.Serializable;

/**
 * Odpowiedź na próbę logowania.
 * <p>
 * Jeśli logowanie jest udane, zawiera obiekt {@link User} reprezentujący sesję.
 * </p>
 */
public class LoginResponse implements Serializable {
    private boolean success;
    private String message;
    /** Zalogowany użytkownik (null w przypadku błędu). */
    private User user;
    private static final long serialVersionUID = 1L;

    public LoginResponse(boolean success, String message, User user) {
        this.success = success;
        this.message = message;
        this.user = user;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public User getUser() { return user; }
}