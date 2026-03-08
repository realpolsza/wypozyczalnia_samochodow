package model;

import java.io.Serializable;

/**
 * Klasa modelu reprezentująca użytkownika systemu wypożyczalni samochodów.
 * <p>
 * Przechowuje dane osobowe, dane uwierzytelniające oraz poziom uprawnień.
 * </p>
 * Implementuje interfejs {@link Serializable}, co pozwala na przesyłanie obiektów użytkownika
 * przez sieć.
 */
public class User implements Serializable {

    /** Unikalny identyfikator użytkownika. */
    private Integer id;

    /** Imię użytkownika. */
    private String imie;

    /** Nazwisko użytkownika. */
    private String nazwisko;

    /** Adres email użytkownika. */
    private String email;

    /** Hasło użytkownika. */
    private String password;

    /**
     * Flaga określająca uprawnienia administratora.
     * true - użytkownik ma uprawnienia administratora.
     * false - zwykły klient.
     */
    private Boolean isAdmin;

    /** Wersja serializacji dla zapewnienia kompatybilności klas. */
    private static final long serialVersionUID = 1L;

    /**
     * Domyślny konstruktor bezargumentowy.
     */
    public User(){};

    /**
     * Konstruktor tworzący nowego użytkownika.
     *
     * @param imie     Imię użytkownika.
     * @param nazwisko Nazwisko użytkownika.
     * @param email    Adres email.
     * @param password Hasło.
     */
    public User(String imie, String nazwisko, String email, String password) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.email = email;
        this.password = password;
    }

    /**
     * Pobiera imię użytkownika.
     *
     * @return Imię.
     */
    public String getImie() {
        return imie;
    }

    /**
     * Ustawia imię użytkownika.
     *
     * @param imie Nowe imię.
     */
    public void setImie(String imie) {
        this.imie = imie;
    }

    /**
     * Pobiera nazwisko użytkownika.
     *
     * @return Nazwisko.
     */
    public String getNazwisko() {
        return nazwisko;
    }

    /**
     * Ustawia nazwisko użytkownika.
     *
     * @param nazwisko Nowe nazwisko.
     */
    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    /**
     * Pobiera adres email.
     *
     * @return Email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Ustawia adres email.
     *
     * @param email Nowy email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Pobiera hasło użytkownika.
     *
     * @return Hasło.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Ustawia hasło użytkownika.
     *
     * @param password Nowe hasło.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Sprawdza, czy użytkownik posiada uprawnienia administratora.
     *
     * @return true, jeśli jest administratorem, false w przeciwnym razie.
     */
    public Boolean getIsAdmin() {
        return isAdmin;
    }

    /**
     * Nadaje lub odbiera uprawnienia administratora.
     *
     * @param value true dla administratora, false dla zwykłego użytkownika.
     */
    public void setIsAdmin(Boolean value){
        this.isAdmin = value;
    }

    /**
     * Ustawia identyfikator użytkownika.
     *
     * @param id Nowe ID.
     */
    public void setID(int id){
        this.id = id;
    }

    /**
     * Ustawia identyfikator użytkownika.
     *
     * @param uid Nowe ID.
     */
    public void setId(int uid) {
        id = uid;
    }

    /**
     * Pobiera identyfikator użytkownika.
     *
     * @return ID użytkownika.
     */
    public Integer getId(){
        return id;
    }

}