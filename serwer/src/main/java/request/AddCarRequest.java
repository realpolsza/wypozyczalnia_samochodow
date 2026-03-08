package request;

import model.Car;

import java.io.Serializable;

/**
 * Obiekt reprezentujący żądanie dodania nowego samochodu do bazy danych.
 * <p>
 * Klasa ta jest przesyłana przez sieć od klienta do serwera. Zawiera obiekt {@link Car}
 * z danymi pojazdu oraz opcjonalnie dane binarne zdjęcia, które ma zostać zapisane na serwerze.
 * Implementuje interfejs {@link Serializable}, aby umożliwić przesyłanie obiektu przez strumienie sieciowe.
 * </p>
 */
public class AddCarRequest implements Serializable {

    /** Obiekt zawierający szczegółowe dane samochodu. */
    private Car car;

    /** Tablica bajtów reprezentująca plik graficzny (zdjęcie samochodu). Może być nullem. */
    private byte[] imageBytes;

    /** Oryginalna nazwa pliku zdjęcia (wraz z rozszerzeniem). */
    private String imageFileName;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowe żądanie dodania samochodu wraz ze zdjęciem.
     *
     * @param car           Obiekt {@link Car} z danymi pojazdu.
     * @param imageBytes    Tablica bajtów zawierająca dane obrazu.
     * @param imageFileName Nazwa pliku obrazu (potrzebna do zapisania pliku na serwerze z odpowiednim rozszerzeniem).
     */
    public AddCarRequest(Car car, byte[] imageBytes, String imageFileName) {
        this.car = car;
        this.imageBytes = imageBytes;
        this.imageFileName = imageFileName;
    }

    /**
     * Tworzy nowe żądanie dodania samochodu bez zdjęcia.
     * <p>
     * Pola dotyczące obrazu (bajty i nazwa pliku) zostaną ustawione na null.
     * </p>
     *
     * @param car Obiekt {@link Car} z danymi pojazdu.
     */
    public AddCarRequest(Car car) {
        this(car, null, null);
    }

    /**
     * Pobiera obiekt samochodu zawarty w żądaniu.
     *
     * @return Obiekt {@link Car}.
     */
    public Car getCar() { return car; }

    /**
     * Pobiera dane binarne zdjęcia.
     *
     * @return Tablica bajtów obrazu lub null, jeśli zdjęcie nie zostało dołączone.
     */
    public byte[] getImageBytes() { return imageBytes; }

    /**
     * Pobiera nazwę pliku zdjęcia.
     *
     * @return Nazwa pliku jako String lub null, jeśli zdjęcie nie zostało dołączone.
     */
    public String getImageFileName() { return imageFileName; }
}