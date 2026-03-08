package request;

import model.User;

import java.io.Serializable;

/**
 * Żądanie pobrania listy samochodów aktualnie wynajmowanych przez konkretnego użytkownika.
 */
public class GetRentedCarsRequest implements Serializable {
    /** Użytkownik, dla którego pobieramy listę aut. */
    private User user;
    private static final long serialVersionUID = 1L;

    public GetRentedCarsRequest(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}