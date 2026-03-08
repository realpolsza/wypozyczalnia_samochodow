package request;

import java.io.Serializable;

/**
 * Żądanie pobrania historii transakcji (wypożyczeń) dla danego ID użytkownika.
 * <p>
 * Służy do wyświetlania historii w panelu "Konto".
 * </p>
 */
public class GetUserRentalsRequest implements Serializable {
    private static final long serialVersionUID = 1L;
    /** ID użytkownika, którego wypożyczenia pobieramy. */
    private final int userId;

    public GetUserRentalsRequest(int userId) {
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }
}