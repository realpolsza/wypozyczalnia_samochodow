package request;

import java.io.Serializable;

/**
 * Odpowiedź na próbę aktualizacji danych użytkownika.
 */
public class UpdateUserResponse implements Serializable {
    private boolean success;
    private String message;
    private static final long serialVersionUID = 1L;

    public UpdateUserResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
}