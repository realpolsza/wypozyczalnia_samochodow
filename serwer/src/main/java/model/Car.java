package model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Klasa modelu reprezentująca samochód w systemie wypożyczalni.
 * <p>
 * Obiekt tej klasy reprezentuje fizyczny pojazd we flocie.
 * Przechowuje stałe dane pojazdu (marka, model, silnik) oraz jego
 * aktualny status dostępności i cenę katalogową za dobę.
 * </p>
 * Implementuje interfejs {@link Serializable}, co pozwala na przesyłanie danych o wypożyczeniach
 * pomiędzy serwerem a klientem.
 */
public class Car implements Serializable {

    /** Wersja serializacji dla zapewnienia kompatybilności klas. */
    private static final long serialVersionUID = 1L;

    /** Unikalny identyfikator samochodu w bazie danych. */
    private int id;

    /** Marka samochodu. */
    private String brand;

    /** Model samochodu. */
    private String model;

    /** Rok produkcji samochodu. */
    private Integer year;

    /** Rodzaj silnika. */
    private String engine;

    /** Rodzaj paliwa. */
    private String fuel;

    /** Nazwa pliku ze zdjęciem samochodu. */
    private String imagePath;

    /** Cena katalogowa wypożyczenia samochodu za jedną dobę (w PLN). */
    private Integer price;

    /**
     * Flaga określająca status dostępności.
     * true - samochód jest wynajęty.
     * false - samochód jest dostępny we flocie.
     */
    private Boolean isRented;

    /** Opis samochodu . */
    private String description;

    private Integer rentPrice;

    private LocalDate dateStart;
    private LocalDate dateEnd;


    /**
     * Domyślny konstruktor.
     */
    public Car() {}

    /**
     * Konstruktor tworzący nowy obiekt samochodu.
     *
     * @param brand       Marka.
     * @param model       Model.
     * @param year        Rok produkcji.
     * @param engine      Silnik.
     * @param fuel        Paliwo.
     * @param imagePath   Ścieżka do zdjęcia.
     * @param price       Cena za dobę.
     * @param description Opis pojazdu.
     */
    public Car(String brand, String model, int year, String engine, String fuel, String imagePath, Integer price, String description) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.engine = engine;
        this.fuel = fuel;
        this.imagePath = imagePath;
        this.price = price;
        this.description = description;
        this.isRented = false;
    }


    /**
     * Pobiera unikalny identyfikator samochodu.
     *
     * @return ID samochodu.
     */
    public int getId() { return id; }

    /**
     * Ustawia unikalny identyfikator samochodu.
     *
     * @param id Nowe ID samochodu.
     */
    public void setID(int id) { this.id = id; }

    /**
     * Pobiera markę samochodu.
     *
     * @return Marka samochodu.
     */
    public String getBrand() { return brand; }

    /**
     * Ustawia markę samochodu.
     *
     * @param brand Nowa marka samochodu.
     */
    public void setBrand(String brand) { this.brand = brand; }

    /**
     * Pobiera model samochodu.
     *
     * @return Model samochodu.
     */
    public String getModel() { return model; }

    /**
     * Ustawia model samochodu.
     *
     * @param model Nowy model samochodu.
     */
    public void setModel(String model) { this.model = model; }

    /**
     * Pobiera rok produkcji samochodu.
     *
     * @return Rok produkcji.
     */
    public int getYear() { return year; }

    /**
     * Ustawia rok produkcji samochodu.
     *
     * @param year Nowy rok produkcji.
     */
    public void setYear(int year) { this.year = year; }

    /**
     * Pobiera informacje o silniku.
     *
     * @return Opis silnika.
     */
    public String getEngine() { return engine; }

    /**
     * Ustawia informacje o silniku.
     *
     * @param engine Nowy opis silnika.
     */
    public void setEngine(String engine) { this.engine = engine; }

    /**
     * Pobiera rodzaj paliwa.
     *
     * @return Rodzaj paliwa.
     */
    public String getFuel() { return fuel; }

    /**
     * Ustawia rodzaj paliwa.
     *
     * @param fuel Nowy rodzaj paliwa.
     */
    public void setFuel(String fuel) { this.fuel = fuel; }

    /**
     * Pobiera nazwę pliku do zdjęcia samochodu na serwerze.
     *
     * @return Nazwa zdjęcia.
     */
    public String getImagePath() { return imagePath; }

    /**
     * Ustawia nazwe zdjęcia samochodu.
     *
     * @param imagePath Nowa nazwa pliku.
     */
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    /**
     * Pobiera cenę wypożyczenia samochodu za jedną dobę.
     *
     * @return Cena w PLN za dzień.
     */
    public Integer getPrice() { return price; }

    /**
     * Ustawia cenę wypożyczenia samochodu za jedną dobę.
     *
     * @param price Nowa cena w PLN.
     */
    public void setPrice(Integer price) { this.price = price; }

    /**
     * Pobiera szczegółowy opis samochodu.
     *
     * @return Opis samochodu.
     */
    public String getDescription() { return description; }

    /**
     * Ustawia szczegółowy opis samochodu.
     *
     * @param description Nowa treść opisu.
     */
    public void setDescription(String description) { this.description = description; }

    public void setRentPrice(int totalPrice) {
        rentPrice=totalPrice;
    }

    public Integer getRentPrice() { return rentPrice; }

    public void setDateStart(LocalDate dateStart) {
        this.dateStart=dateStart;
    }

    public void setDateEnd(LocalDate dateEnd) {
        this.dateEnd=dateEnd;
    }
}