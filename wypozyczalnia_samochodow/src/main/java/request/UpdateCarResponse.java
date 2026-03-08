package request;

import java.io.Serializable;

/**
 * Odpowiedź na próbę edycji samochodu.
 */
public class UpdateCarResponse implements Serializable {
    private static final long serialVersionUID = 1L;
    private boolean success;
    private String message;

    public UpdateCarResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
}