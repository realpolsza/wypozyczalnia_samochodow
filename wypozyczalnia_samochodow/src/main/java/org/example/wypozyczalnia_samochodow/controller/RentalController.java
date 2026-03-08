package org.example.wypozyczalnia_samochodow.controller;

import javafx.concurrent.Task;
import model.Car;
import model.Rent;
import model.User;
import network.Client;
import request.*;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

/**
 * Kontroler odpowiedzialny za obsługę procesów wypożyczania samochodów.
 * <p>
 * Klasa ta pośredniczy między widokiem a serwerem w operacjach takich jak:
 * <ul>
 * <li>Tworzenie nowych rezerwacji,</li>
 * <li>Pobieranie wypożyczeń dla konkretnego użytkownika,</li>
 * <li>Zarządzanie wszystkimi wypożyczeniami.</li>
 * </ul>
 * Wszystkie metody zwracają obiekty {@link Task}, co pozwala na asynchroniczne wykonywanie operacji sieciowych.
 * </p>
 */
public class RentalController {

    /**
     * Domyślny konstruktor kontrolera wypożyczeń.
     */
    public RentalController() {
    }

    /**
     * Tworzy zadanie rezerwacji samochodu dla podanego użytkownika.
     *
     * @param user Użytkownik dokonujący rezerwacji.
     * @param car Wybrany samochód.
     * @param from Data rozpoczęcia wynajmu.
     * @param to Data zakończenia wynajmu.
     * @param cost Całkowity koszt wynajmu.
     * @return {@link Task} zwracający true, jeśli rezerwacja zakończyła się sukcesem.
     */
    public Task<Boolean> rentCarTask(User user, Car car, LocalDate from, LocalDate to, int cost) {
        return new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                Client client = new Client();
                RentCarResponse response = (RentCarResponse) client.sendRequest(new RentCarRequest(user, car, from, to, cost));
                return response != null && response.isSuccess();
            }
        };
    }

    /**
     * Pobiera listę wszystkich wypożyczeń w systemie.
     *
     * @return {@link Task} zwracający listę wszystkich obiektów {@link Rent}.
     */
    public Task<List<Rent>> getAllRentalsTask() {
        return new Task<>() {
            @Override
            protected List<Rent> call() throws Exception {
                Client client = new Client();
                Object response = client.sendRequest(new GetAllRentalsRequest());
                if (response instanceof GetAllRentalsResponse res) {
                    return res.getRentals();
                }
                return null;
            }
        };
    }

    /**
     * Usuwa wybrane wypożyczenie z systemu (anulowanie rezerwacji).
     *
     * @param rent Obiekt wypożyczenia do usunięcia.
     * @return {@link Task} zwracający true, jeśli operacja się powiodła.
     */
    public Task<Boolean> deleteRentalTask(Rent rent) {
        return new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                Client client = new Client();
                Object response = client.sendRequest(new DeleteRentalRequest(rent.getId()));
                if (response instanceof DeleteRentalResponse res) {
                    return res.isSuccess();
                }
                return false;
            }
        };
    }

    /**
     * Pobiera historię wypożyczeń danego użytkownika.
     * <p>
     * Metoda zwraca listę obiektów {@link Rent},
     * które zawierają pełne informacje o transakcji.
     * </p>
     *
     * @param user Użytkownik, którego wypożyczenia pobieramy.
     * @return {@link Task} zwracający listę obiektów {@link Rent}. W przypadku błędu zwraca pustą listę.
     */
    public Task<List<Rent>> getUserRentalsTask(User user) {
        return new Task<>() {
            @Override
            protected List<Rent> call() throws Exception {
                Client client = new Client();
                if (user == null) {
                    return List.of();
                }
                GetUserRentalsRequest req = new GetUserRentalsRequest(user.getId());

                Object responseObj = client.sendRequest(req);

                if (responseObj instanceof GetUserRentalsResponse response) {
                    if (response.isSuccess()) {
                        return response.getRentals();
                    } else {
                        System.err.println("Błąd pobierania wypożyczeń: " + response.getMessage());
                    }
                }

                return List.of();
            }
        };
    }
}