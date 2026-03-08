package request;

import java.io.Serializable;

/**
 * Odpowiedź na żądanie rejestracji użytkownika.
 */
public class SaveUserResponse implements Serializable {
    private boolean success;
    private String message;
    private static final long serialVersionUID = 1L;

    public SaveUserResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}