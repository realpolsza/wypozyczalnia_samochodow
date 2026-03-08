package request;

import model.Car;
import model.User;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Żądanie dokonania rezerwacji samochodu.
 * <p>
 * Zawiera wszystkie dane niezbędne do utworzenia rekordu wypożyczenia w bazie.
 * </p>
 */
public class RentCarRequest implements Serializable {
    private User user;
    private Car car;
    private LocalDate startDate;
    private LocalDate endDate;
    private int totalPrice;
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy żądanie rezerwacji.
     *
     * @param user Użytkownik wypożyczający.
     * @param car Wybrany samochód.
     * @param startDate Data rozpoczęcia.
     * @param endDate Data zakończenia.
     * @param totalPrice Całkowity koszt wyliczony przez klienta.
     */
    public RentCarRequest(User user, Car car, LocalDate startDate, LocalDate endDate, int totalPrice) {
        this.user = user;
        this.car = car;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
    }

    public User getUser() { return user; }
    public Car getCar() { return car; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getTotalPrice() { return totalPrice; }
}