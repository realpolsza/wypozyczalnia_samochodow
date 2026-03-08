package request;

import model.Car;

import java.io.Serializable;

/**
 * Żądanie aktualizacji danych istniejącego samochodu.
 * <p>
 * Używane w panelu administratora do edycji parametrów pojazdu.
 * </p>
 */
public class UpdateCarRequest implements Serializable {
    private static final long serialVersionUID = 1L;
    /** Samochód ze zaktualizowanymi danymi. */
    private Car car;

    public UpdateCarRequest(Car car) {
        this.car = car;
    }

    public Car getCar() {
        return car;
    }
}