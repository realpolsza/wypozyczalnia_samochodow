package request;

import model.User;

import java.io.Serializable;
import java.util.List;

/**
 * Odpowiedź z listą wszystkich użytkowników systemu.
 */
public class GetUsersResponse implements Serializable {
    private boolean success;
    private String message;
    /** Lista użytkowników. */
    private List<User> users;
    private static final long serialVersionUID = 1L;

    public GetUsersResponse(boolean success, String message, List<User> users) {
        this.success = success;
        this.message = message;
        this.users = users;
    }

    public boolean isSuccess() { return success; }
    public List<User> getUsers() { return users; }
}