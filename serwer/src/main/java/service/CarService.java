package service;

import model.Car;
import repository.CarRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 * Serwis realizujący logikę biznesową związaną z zarządzaniem flotą samochodów.
 * <p>
 * Odpowiada za walidację danych pojazdu przed zapisem (np. sprawdzenie roku produkcji, ceny)
 * oraz pośredniczy w komunikacji między kontrolerem a repozytorium {@link CarRepository}.
 * </p>
 */
public class CarService {

    private final CarRepository carRepository;

    public CarService() {
        this.carRepository = new CarRepository();
    }

    /**
     * Pobiera listę samochodów dostępnych do wypożyczenia (niewynajętych w chwili obecnej).
     *
     * @return Lista dostępnych aut.
     * @throws SQLException Błąd dostępu do danych.
     */
    public List<Car> getAllAvailableCars() throws SQLException {
        return carRepository.findAllAvailable();
    }

    /**
     * Pobiera pełną listę samochodów (zarówno dostępnych, jak i zajętych).
     *
     * @return Lista wszystkich aut.
     * @throws SQLException Błąd dostępu do danych.
     */
    public List<Car> getAllCars() throws SQLException {
        return carRepository.findAll();
    }

    /**
     * Wyszukuje samochody pasujące do wzorca tekstowego.
     *
     * @param like Fraza wyszukiwania (marka lub model).
     * @return Lista znalezionych aut.
     * @throws SQLException Błąd dostępu do danych.
     */
    public List<Car> findCars(String like) throws SQLException {
        String searchPattern = "%" + like + "%";
        return carRepository.findByBrandOrModel(searchPattern);
    }

    /**
     * Zapisuje nowy samochód w systemie po uprzedniej walidacji.
     *
     * @param car Obiekt samochodu do zapisania.
     * @return true, jeśli walidacja i zapis przebiegły pomyślnie.
     */
    public boolean saveCar(Car car) throws SQLException {
        try {
            validateCar(car);

            return carRepository.save(car);

        } catch (IllegalArgumentException e) {
            System.err.println("Błąd walidacji przy dodawaniu auta: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            System.err.println("Błąd bazy danych: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Aktualizuje dane istniejącego samochodu.
     *
     * @param car Obiekt samochodu ze zaktualizowanymi polami.
     * @return true, jeśli walidacja i aktualizacja przebiegły pomyślnie.
     */
    public boolean updateCar(Car car) throws SQLException {
        try {
            validateCar(car);

            return carRepository.update(car);

        } catch (IllegalArgumentException e) {
            System.err.println("Błąd walidacji przy edycji auta: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            System.err.println("Błąd bazy danych: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Usuwa samochód z systemu.
     *
     * @param car Obiekt samochodu do usunięcia.
     * @return true, jeśli usunięcie się powiodło.
     * @throws SQLException Błąd bazy danych.
     */
    public boolean deleteCar(Car car) throws SQLException {
        if (car == null || car.getId() <= 0) {
            System.err.println("Nieprawidłowe ID auta do usunięcia");
            return false;
        }
        return carRepository.delete(car.getId());
    }

    /**
     * Przeprowadza szczegółową walidację danych samochodu.
     * <p>
     * Sprawdza m.in.:
     * <ul>
     * <li>Czy pola tekstowe nie są puste.</li>
     * <li>Czy rok produkcji mieści się w przedziale 1900 - rok bieżący + 1.</li>
     * <li>Czy cena jest dodatnia.</li>
     * <li>Czy opis nie przekracza 1000 znaków.</li>
     * </ul>
     * </p>
     *
     * @param car Obiekt do sprawdzenia.
     * @throws IllegalArgumentException Jeśli którykolwiek warunek nie jest spełniony.
     */
    private void validateCar(Car car) {
        if (car == null) {
            throw new IllegalArgumentException("Obiekt Car nie może być nullem.");
        }

        if (isNullOrEmpty(car.getBrand())) {
            throw new IllegalArgumentException("Marka jest wymagana.");
        }
        if (isNullOrEmpty(car.getModel())) {
            throw new IllegalArgumentException("Model jest wymagany.");
        }
        if (isNullOrEmpty(car.getEngine())) {
            throw new IllegalArgumentException("Silnik jest wymagany.");
        }
        if (isNullOrEmpty(car.getFuel())) {
            throw new IllegalArgumentException("Rodzaj paliwa jest wymagany.");
        }

        int currentYear = LocalDate.now().getYear();
        if (car.getYear() < 1900 || car.getYear() > currentYear + 1) {
            throw new IllegalArgumentException("Rok produkcji musi być między 1900 a " + (currentYear + 1));
        }

        if (car.getPrice() <= 0) {
            throw new IllegalArgumentException("Cena musi być większa od zera.");
        }

        if (car.getDescription() != null && car.getDescription().length() > 1000) {
            throw new IllegalArgumentException("Opis jest zbyt długi (max 1000 znaków).");
        }
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}