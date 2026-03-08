package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

/**
 * Klasa zarządzająca połączeniem z bazą danych SQL.
 * <p>
 * Odpowiada za wczytanie konfiguracji z pliku {@code db.properties} znajdującego się w zasobach projektu
 * oraz udostępnianie aktywnych obiektów {@link Connection} dla innych części systemu serwerowego.
 * Wykorzystuje wzorzec do tworzenia połączeń JDBC.
 * </p>
 */
public class Database {

    /**
     * Obiekt przechowujący konfigurację bazy danych (URL, nazwę użytkownika, hasło).
     * Jest inicjalizowany raz w bloku statycznym przy załadowaniu klasy.
     */
    private static final Properties properties = new Properties();

    /*
     * Blok statyczny inicjalizujący konfigurację.
     * Próbuje wczytać plik "db.properties" z classpath.
     * W przypadku niepowodzenia rzuca wyjątek RuntimeException, zatrzymując start serwera.
     */
    static {
        try (InputStream is = Database.class.getClassLoader().getResourceAsStream("db.properties")) {

            if (is == null) {
                throw new RuntimeException("Nie znaleziono pliku db.properties");
            }

            properties.load(is);
            System.out.println("Załadowano zawartość db.properties");

        } catch (IOException e) {
            throw new RuntimeException("Błąd ładowania konfiguracji bazy", e);
        }
    }

    /**
     * Tworzy i zwraca nowe połączenie z bazą danych.
     * <p>
     * Metoda korzysta z danych (URL, user, password) załadowanych wcześniej do obiektu {@code properties}.
     * Każde wywołanie tej metody otwiera nową sesję z bazą danych.
     * </p>
     *
     * @return Aktywny obiekt {@link Connection} do bazy danych.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                properties.getProperty("db.url"),
                properties.getProperty("db.username"),
                properties.getProperty("db.password")
        );
    }
}