package request;

import java.io.Serializable;

/**
 * Żądanie logowania do systemu.
 * <p>
 * Przesyła dane uwierzytelniające wprowadzone przez użytkownika.
 * </p>
 */
public class LoginRequest implements Serializable {
    private String email;
    private String password;
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy żądanie logowania.
     * @param email Adres email (login).
     * @param password Hasło użytkownika.
     */
    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
}