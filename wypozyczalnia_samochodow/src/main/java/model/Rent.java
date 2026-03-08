package model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Klasa modelu reprezentująca pojedynczą transakcję wypożyczenia samochodu.
 * <p>
 * Obiekt tej klasy przechowuje informacje o tym:
 * <ul>
 * <li>Kto wypożyczył ({@link User}),</li>
 * <li>Co wypożyczył ({@link Car}),</li>
 * <li>W jakim terminie (data od/do),</li>
 * <li>Jaki był całkowity koszt tej usługi.</li>
 * </ul>
 * Implementuje interfejs {@link Serializable}, co pozwala na przesyłanie danych o wypożyczeniach
 * pomiędzy serwerem a klientem.
 */
public class Rent implements Serializable {

    /**
     * Wersja serializacji dla zapewnienia kompatybilności klas.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Unikalny identyfikator wypożyczenia.
     */
    private int id;

    /**
     * Użytkownik, który dokonał rezerwacji.
     */
    private User user;

    /**
     * Samochód, który jest przedmiotem rezerwacji.
     */
    private Car car;

    /**
     * Data rozpoczęcia okresu wypożyczenia.
     */
    private LocalDate dateStart;

    /**
     * Data zakończenia okresu wypożyczenia.
     */
    private LocalDate dateEnd;

    /**
     * Całkowity koszt wypożyczenia.
     */
    private int totalPrice;

    /**
     * Domyślny konstruktor bezargumentowy.
     */
    public Rent() {
    }

    /**
     * Konstruktor tworzący obiekt wypożyczenia.
     *
     * @param id         Unikalne ID wypożyczenia.
     * @param user       Obiekt użytkownika wypożyczającego.
     * @param car        Obiekt wypożyczanego samochodu.
     * @param dateStart  Data rozpoczęcia.
     * @param dateEnd    Data zakończenia.
     * @param totalPrice Całkowita cena za okres wypożyczenia.
     */
    public Rent(int id, User user, Car car, LocalDate dateStart, LocalDate dateEnd, int totalPrice) {
        this.id = id;
        this.user = user;
        this.car = car;
        this.dateStart = dateStart;
        this.dateEnd = dateEnd;
        this.totalPrice = totalPrice;
    }

    /**
     * Pobiera unikalny identyfikator wypożyczenia.
     *
     * @return ID wypożyczenia.
     */
    public int getId() {
        return id;
    }

    /**
     * Ustawia unikalny identyfikator wypożyczenia.
     *
     * @param id Nowe ID wypożyczenia.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Pobiera obiekt użytkownika przypisanego do tego wypożyczenia.
     *
     * @return Obiekt {@link User}.
     */
    public User getUser() {
        return user;
    }

    /**
     * Przypisuje użytkownika do wypożyczenia.
     *
     * @param user Nowy użytkownik.
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Pobiera obiekt samochodu przypisanego do tego wypożyczenia.
     *
     * @return Obiekt {@link Car}.
     */
    public Car getCar() {
        return car;
    }

    /**
     * Przypisuje samochód do transakcji wypożyczenia.
     *
     * @param car Nowy obiekt samochodu.
     */
    public void setCar(Car car) {
        this.car = car;
    }

    /**
     * Pobiera datę rozpoczęcia wypożyczenia.
     *
     * @return Data początkowa.
     */
    public LocalDate getDateStart() {
        return dateStart;
    }

    /**
     * Ustawia datę rozpoczęcia wypożyczenia.
     *
     * @param dateStart Nowa data początkowa.
     */
    public void setDateStart(LocalDate dateStart) {
        this.dateStart = dateStart;
    }

    /**
     * Pobiera datę zakończenia wypożyczenia.
     *
     * @return Data końcowa.
     */
    public LocalDate getDateEnd() {
        return dateEnd;
    }

    /**
     * Ustawia datę zakończenia wypożyczenia.
     *
     * @param dateEnd Nowa data końcowa.
     */
    public void setDateEnd(LocalDate dateEnd) {
        this.dateEnd = dateEnd;
    }

    /**
     * Pobiera całkowity koszt wypożyczenia.
     *
     * @return Cena całkowita wypożyczenia.
     */
    public int getTotalPrice() {
        return totalPrice;
    }

    /**
     * Ustawia całkowity koszt wypożyczenia.
     *
     * @param totalPrice Nowa cena całkowita.
     */
    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }
}