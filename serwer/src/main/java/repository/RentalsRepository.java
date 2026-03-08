package repository;

import database.Database;
import model.Car;
import model.Rent;
import model.User;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Repozytorium zarządzające operacjami na tabeli 'rentals' (wypożyczenia).
 * <p>
 * Odpowiada za tworzenie rezerwacji, sprawdzanie dostępności terminów,
 * oraz pobieranie historii wypożyczeń dla użytkowników i administratorów.
 * </p>
 */
public class RentalsRepository {

    /**
     * Pobiera listę wypożyczeń dla konkretnego użytkownika.
     * <p>
     * Metoda wykonuje złączenie (JOIN) tabeli wypożyczeń z tabelą samochodów,
     * aby zwrócić pełne obiekty {@link Rent} zawierające w sobie obiekt {@link Car}.
     * </p>
     *
     * @param userId ID użytkownika.
     * @return Lista wypożyczeń (obiektów Rent).
     */
    public List<Rent> findByUserId(int userId) throws SQLException {
        List<Rent> rentals = new ArrayList<>();
        //Łączymy tabelę rents z cars, aby pobrać szczegóły auta w jednym zapytaniu
        String sql = "SELECT r.id, r.date_start, r.date_end, r.total_price, " +
                "c.id as car_id, c.brand, c.model, c.year, c.engine, c.fuel, c.price, c.image_path, c.description " +
                "FROM rentals r " +
                "JOIN cars c ON r.car_id = c.id " +
                "WHERE r.user_id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Car car = new Car();
                car.setID(rs.getInt("car_id"));
                car.setBrand(rs.getString("brand"));
                car.setModel(rs.getString("model"));
                car.setYear(rs.getInt("year"));
                car.setEngine(rs.getString("engine"));
                car.setFuel(rs.getString("fuel"));
                car.setPrice(rs.getInt("price"));
                car.setImagePath(rs.getString("image_path"));
                car.setDescription(rs.getString("description"));


                Rent rent = new Rent();
                rent.setId(rs.getInt("id"));


                Date sqlDateStart = rs.getDate("date_start");
                Date sqlDateEnd = rs.getDate("date_end");

                if (sqlDateStart != null) rent.setDateStart(sqlDateStart.toLocalDate());
                if (sqlDateEnd != null) rent.setDateEnd(sqlDateEnd.toLocalDate());

                rent.setTotalPrice(rs.getInt("total_price"));


                rent.setCar(car);


                User user = new User();
                user.setID(userId);
                rent.setUser(user);

                rentals.add(rent);
            }
        }
        return rentals;
    }

    /**
     * Sprawdza, czy samochód jest dostępny w podanym przedziale czasowym.
     * <p>
     * Sprawdza, czy istnieje jakakolwiek rezerwacja dla danego auta,
     * której daty pokrywają się z żądanym terminem.
     * </p>
     *
     * @param carId ID samochodu.
     * @param start Data początku wypożyczenia.
     * @param end Data końca wypożyczenia.
     * @return true, jeśli samochód JEST dostępny (brak kolizji terminów); false, jeśli jest zajęty.
     */
    public boolean checkAvailability(int carId, LocalDate start, LocalDate end) throws SQLException {
        String sql = "SELECT 1 FROM rentals WHERE car_id = ? AND date_start <= ? AND date_end >= ? LIMIT 1";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, carId);
            stmt.setDate(2, Date.valueOf(end));
            stmt.setDate(3, Date.valueOf(start));

            try (ResultSet rs = stmt.executeQuery()) {
                return !rs.next();
            }
        }
    }

    /**
     * Zapisuje nową rezerwację w bazie danych.
     *
     * @param userId ID użytkownika wypożyczającego.
     * @param carId ID samochodu.
     * @param start Data rozpoczęcia.
     * @param end Data zakończenia.
     * @param totalPrice Całkowity koszt wynajmu.
     * @return true, jeśli rezerwacja została pomyślnie zapisana.
     */
    public boolean save(int userId, int carId, LocalDate start, LocalDate end, int totalPrice) throws SQLException {
        String sql = "INSERT INTO rentals (user_id, car_id, date_start, date_end, total_price) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, carId);
            stmt.setDate(3, Date.valueOf(start));
            stmt.setDate(4, Date.valueOf(end));
            stmt.setInt(5, totalPrice);

            return stmt.executeUpdate() > 0;

        }
    }

    /**
     * Pobiera listę obiektów {@link Car}, które są aktualnie wypożyczone przez użytkownika.
     *
     * @param userId ID użytkownika.
     * @return Lista samochodów (z danymi o wypożyczeniu).
     */
    public List<Car> findRentedCarsByUser(int userId) throws SQLException {
        String sql = "SELECT c.brand, c.model, c.year, c.engine, c.fuel, r.total_price, r.date_start, r.date_end " +
                "FROM cars c JOIN rentals r ON c.id=r.car_id WHERE user_id = ?";
        List<Car> cars = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Car car = new Car();
                    car.setBrand(rs.getString("brand"));
                    car.setModel(rs.getString("model"));
                    car.setYear(rs.getInt("year"));
                    car.setEngine(rs.getString("engine"));
                    car.setFuel(rs.getString("fuel"));

                    car.setRentPrice(rs.getInt("total_price"));
                    car.setDateStart(rs.getDate("date_start").toLocalDate());
                    car.setDateEnd(rs.getDate("date_end").toLocalDate());

                    cars.add(car);
                }
            }
        }
        return cars;
    }

    /**
     * Pobiera listę wszystkich rezerwacji w systemie.
     * <p>
     * Zapytanie łączy tabele rentals, users oraz cars, aby zwrócić kompletną informację
     * o tym kto, co i kiedy wypożyczył.
     * </p>
     *
     * @return Pełna lista wypożyczeń.
     */
    public List<Rent> findAll() throws SQLException {
        List<Rent> rentals = new ArrayList<>();
        String sql = "SELECT r.id, r.date_start, r.date_end, r.total_price, " +
                "u.id as uid, u.email, u.name, u.surname, " +
                "c.id as cid, c.brand, c.model " +
                "FROM rentals r " +
                "JOIN users u ON r.user_id = u.id " +
                "JOIN cars c ON r.car_id = c.id";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("uid"));
                user.setEmail(rs.getString("email"));
                user.setImie(rs.getString("name"));
                user.setNazwisko(rs.getString("surname"));

                Car car = new Car();
                car.setID(rs.getInt("cid"));
                car.setBrand(rs.getString("brand"));
                car.setModel(rs.getString("model"));

                Rent rent = new Rent();
                rent.setId(rs.getInt("id"));
                rent.setDateStart(rs.getDate("date_start").toLocalDate());
                rent.setDateEnd(rs.getDate("date_end").toLocalDate());
                rent.setTotalPrice(rs.getInt("total_price"));

                rent.setUser(user);
                rent.setCar(car);

                rentals.add(rent);
            }
        }
        return rentals;
    }

    /**
     * Usuwa (anuluje) wypożyczenie z bazy danych.
     *
     * @param rentId ID wypożyczenia do usunięcia.
     * @return true, jeśli operacja zakończyła się sukcesem.
     */
    public boolean delete(int rentId) throws SQLException {
        String sql = "DELETE FROM rentals WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, rentId);
            return stmt.executeUpdate() > 0;

        }
    }
}