package request;

import java.io.Serializable;

/**
 * Odpowiedź serwera na próbę rezerwacji.
 * <p>
 * Informuje, czy rezerwacja została pomyślnie zapisana.
 * </p>
 */
public class RentCarResponse implements Serializable {
    private boolean success;
    private String message;
    private static final long serialVersionUID = 1L;

    public RentCarResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
}