package service;

import model.Car;
import model.Rent;
import model.User;
import repository.RentalsRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 * Serwis zarządzający procesem wynajmu samochodów.
 * <p>
 * Odpowiada za kluczową logikę biznesową systemu rezerwacji:
 * <ul>
 * <li>Sprawdzanie dostępności terminów (aby uniknąć nałożenia się rezerwacji).</li>
 * <li>Walidację dat (data początkowa nie może być późniejsza niż końcowa).</li>
 * <li>Przetwarzanie finalizacji wypożyczenia.</li>
 * </ul>
 * </p>
 */
public class RentalsService {

    private final RentalsRepository rentalsRepository;

    public RentalsService()  {
        this.rentalsRepository = new RentalsRepository();
    }

    /**
     * Pobiera historię wypożyczeń dla konkretnego użytkownika.
     * @param userId ID użytkownika.
     * @return Lista wypożyczeń.
     */
    public List<Rent> getRentalsByUserId(int userId) throws SQLException {
        if (userId <= 0) return List.of();
        return rentalsRepository.findByUserId(userId);
    }

    /**
     * Dokonuje rezerwacji samochodu.
     * <p>
     * Metoda wykonuje szereg sprawdzeń:
     * <ol>
     * <li>Czy dane wejściowe nie są nullem.</li>
     * <li>Czy data startu nie jest z przeszłości.</li>
     * <li>Czy data startu jest przed datą końca.</li>
     * <li>Czy cena jest dodatnia.</li>
     * <li><b>Czy samochód jest faktycznie dostępny w bazie danych w tym terminie.</b></li>
     * </ol>
     * </p>
     *
     * @param user Użytkownik wypożyczający.
     * @param car Samochód do wypożyczenia.
     * @param start Data rozpoczęcia.
     * @param end Data zakończenia.
     * @param totalPrice Całkowity koszt.
     * @return true, jeśli rezerwacja została pomyślnie utworzona.
     */
    public boolean saveRent(User user, Car car, LocalDate start, LocalDate end, int totalPrice) throws SQLException {
        if (user == null || car == null) {
            System.err.println("Błąd: Użytkownik lub auto jest nullem.");
            return false;
        }
        if (start == null || end == null) {
            System.err.println("Błąd: Daty nie mogą być puste.");
            return false;
        }
        if (start.isBefore(LocalDate.now())) {
            System.err.println("Błąd: Data wypożyczenia nie może być z przeszłości.");
            return false;
        }
        if (start.isAfter(end)) {
            System.err.println("Błąd: Data rozpoczęcia jest późniejsza niż zakończenia.");
            return false;
        }
        if (totalPrice <= 0) {
            System.err.println("Błąd: Cena musi być dodatnia.");
            return false;
        }

        //Kluczowe sprawdzenie dostępności w bazie danych
        if (!rentalsRepository.checkAvailability(car.getId(), start, end)) {
            System.err.println("Błąd: Auto jest niedostępne w wybranym terminie.");
            return false;
        }

        return rentalsRepository.save(user.getId(), car.getId(), start, end, totalPrice);
    }

    /**
     * Pobiera listę aut aktualnie wypożyczonych przez użytkownika.
     * @param user Obiekt użytkownika.
     * @return Lista samochodów.
     */
    public List<Car> getRentedCars(User user) throws SQLException {
        if (user == null) {
            return List.of();
        }
        return rentalsRepository.findRentedCarsByUser(user.getId());
    }

    /**
     * Pobiera wszystkie wypożyczenia w systemie.
     * @return Lista wszystkich obiektów Rent.
     */
    public List<Rent> getAllRentals() throws SQLException {
        return rentalsRepository.findAll();
    }

    /**
     * Anuluje (usuwa) wypożyczenie.
     * @param rentId ID wypożyczenia.
     * @return true, jeśli operacja się powiodła.
     */
    public boolean deleteRental(int rentId) throws SQLException {
        if (rentId <= 0) {
            System.err.println("Błąd: Nieprawidłowe ID wypożyczenia.");
            return false;
        }
        return rentalsRepository.delete(rentId);
    }
}