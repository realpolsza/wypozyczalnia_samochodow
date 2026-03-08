package repository;

import database.Database;
import model.Car;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repozytorium odpowiedzialne za operacje na tabeli 'cars' w bazie danych.
 * <p>
 * Klasa udostępnia metody do zarządzania flotą pojazdów, w tym wyszukiwanie, dodawanie, edycję oraz usuwanie samochodów.
 * </p>
 */
public class CarRepository {

    /**
     * Pobiera listę samochodów, które są aktualnie dostępne do wypożyczenia.
     * <p>
     * Metoda wykonuje zapytanie SQL z użyciem <code>LEFT JOIN</code> do tabeli wypożyczeń,
     * wykluczając samochody, które posiadają aktywną rezerwację w dniu dzisiejszym
     * (data początkowa <= dziś <= data końcowa).
     * </p>
     *
     * @return Lista dostępnych obiektów {@link Car}.
     * @throws SQLException W przypadku błędu połączenia z bazą lub wykonania zapytania.
     */
    public List<Car> findAllAvailable() throws SQLException {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT c.*\n" +
                "FROM cars c\n" +
                "LEFT JOIN rentals r\n" +
                "ON c.id = r.car_id\n" +
                "AND r.date_start <= CURRENT_DATE\n" +
                "AND r.date_end >= CURRENT_DATE\n" +
                "WHERE r.id IS NULL;";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                cars.add(mapCar(rs));
            }
        }
        return cars;
    }

    /**
     * Pobiera wszystkie samochody znajdujące się w bazie danych, bez względu na ich stan.
     *
     * @return Pełna lista obiektów {@link Car}.
     * @throws SQLException W przypadku błędu bazy danych.
     */
    public List<Car> findAll() throws SQLException {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                cars.add(mapCar(rs));
            }
        }
        return cars;
    }

    /**
     * Wyszukuje dostępne samochody pasujące do podanego wzorca (marka lub model).
     * <p>
     * Podobnie jak {@link #findAllAvailable()}, metoda zwraca tylko te auta, które nie są
     * obecnie wypożyczone. Wyszukiwanie odbywa się przy użyciu klauzuli <code>LIKE</code>.
     * </p>
     *
     * @param searchPattern Fraza wyszukiwania.
     * @return Lista pasujących i dostępnych samochodów.
     * @throws SQLException W przypadku błędu bazy danych.
     */
    public List<Car> findByBrandOrModel(String searchPattern) throws SQLException {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT c.*\n" +
                "FROM cars c\n" +
                "LEFT JOIN rentals r\n" +
                "    ON c.id = r.car_id\n" +
                "   AND r.date_start <= CURRENT_DATE\n" +
                "   AND r.date_end >= CURRENT_DATE\n" +
                "WHERE r.id IS NULL\n" +
                "  AND (c.brand LIKE ? OR c.model LIKE ?);";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    cars.add(mapCar(rs));
                }
            }
        }
        return cars;
    }

    /**
     * Zapisuje nowy samochód w bazie danych.
     * <p>
     * Jeśli operacja się powiedzie, przekazany obiekt {@code car} zostanie zaktualizowany
     * o ID wygenerowane przez bazę danych.
     * </p>
     *
     * @param car Obiekt samochodu do zapisania.
     * @return true, jeśli zapis się powiódł.
     * @throws SQLException W przypadku błędu bazy danych lub braku możliwości pobrania wygenerowanego ID.
     */
    public boolean save(Car car) throws SQLException {
        String sql = "INSERT INTO cars (brand, model, year, engine, fuel, image_path, price, description) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, car.getBrand());
            stmt.setString(2, car.getModel());
            stmt.setInt(3, car.getYear());
            stmt.setString(4, car.getEngine());
            stmt.setString(5, car.getFuel());
            stmt.setString(6, car.getImagePath());
            stmt.setInt(7, car.getPrice());
            stmt.setString(8, car.getDescription());

            if (stmt.executeUpdate() == 0) {
                return false;
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    car.setID(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Nie udało się pobrać ID nowego auta");
                }
            }
        }
        return true;
    }

    /**
     * Usuwa samochód z bazy danych na podstawie jego identyfikatora.
     *
     * @param carId ID samochodu do usunięcia.
     * @return true, jeśli usunięto rekord.
     * @throws SQLException W przypadku błędu bazy danych.
     */
    public boolean delete(int carId) throws SQLException {
        String sql = "DELETE FROM cars WHERE id=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, carId);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Aktualizuje dane istniejącego samochodu.
     *
     * @param car Obiekt samochodu ze zaktualizowanymi polami. Musi posiadać poprawne ID.
     * @return true, jeśli aktualizacja się powiodła.
     * @throws SQLException W przypadku błędu bazy danych.
     */
    public boolean update(Car car) throws SQLException {
        String query = "UPDATE cars SET brand=?, model=?, year=?, engine=?, fuel=?, price=?, description=?, image_path=? WHERE id=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, car.getBrand());
            stmt.setString(2, car.getModel());
            stmt.setInt(3, car.getYear());
            stmt.setString(4, car.getEngine());
            stmt.setString(5, car.getFuel());
            stmt.setInt(6, car.getPrice());
            stmt.setString(7, car.getDescription());
            stmt.setString(8, car.getImagePath());
            stmt.setInt(9, car.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Metoda pomocnicza mapująca wiersz z ResultSet na obiekt Car.
     *
     * @param rs Wynik zapytania SQL ustawiony na konkretnym wierszu.
     * @return Wypełniony obiekt {@link Car}.
     * @throws SQLException Błąd odczytu danych z ResultSet.
     */
    private Car mapCar(ResultSet rs) throws SQLException {
        Car car = new Car(
                rs.getString("brand"),
                rs.getString("model"),
                rs.getInt("year"),
                rs.getString("engine"),
                rs.getString("fuel"),
                rs.getString("image_path"),
                rs.getInt("price"),
                rs.getString("description")
        );
        car.setID(rs.getInt("id"));
        return car;
    }
}