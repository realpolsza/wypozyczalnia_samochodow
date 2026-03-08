package request;

import model.Car;

import java.io.Serializable;

/**
 * Obiekt żądania służący do usunięcia samochodu z bazy danych.
 * <p>
 * Klasa przesyłana z klienta do serwera.
 * Zawiera obiekt {@link Car}, który identyfikuje pojazd przeznaczony do usunięcia.
 * </p>
 */
public class DeleteCarRequest implements Serializable {

    /** Obiekt samochodu, który ma zostać usunięty z systemu. */
    private Car car;

    /** Unikalny identyfikator wersji dla mechanizmu serializacji. */
    private static final long serialVersionUID = 1L;

    /**
     * Tworzy nowe żądanie usunięcia wskazanego samochodu.
     *
     * @param car Obiekt {@link Car} do usunięcia.
     */
    public DeleteCarRequest(Car car) {
        this.car = car;
    }

    public Car getCar() {
        return car;
    }
}