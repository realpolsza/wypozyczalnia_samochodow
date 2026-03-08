package org.example.server;

import request.*;
import service.RentalsService;
import model.Rent;
import model.Car;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;

/**
 * Kontroler serwerowy odpowiedzialny za obsługę wypożyczeń samochodów.
 * <p>
 * Zarządza procesem rezerwacji, pobieraniem rejestru wypożyczeń
 * oraz usuwaniem/anulowaniem rezerwacji.
 * </p>
 */
public class RentController {

    /** Serwis realizujący logikę biznesową wypożyczeń. */
    private final RentalsService rentalsService = new RentalsService();

    /**
     * Dyspozytor żądań związanych z wynajmem.
     *
     * @param req Obiekt żądania.
     * @param out Strumień wyjściowy.
     * @throws IOException Błąd sieciowy.
     */
    public void handle(Object req, ObjectOutputStream out) throws IOException {
        if (req instanceof RentCarRequest r) handleRentRequest(r, out);
        else if (req instanceof GetRentedCarsRequest r) handleGetRentedCars(out, r);
        else if (req instanceof GetAllRentalsRequest) handleGetAllRentals(out);
        else if (req instanceof DeleteRentalRequest r) handleDeleteRental(out, r);
        else if (req instanceof GetUserRentalsRequest r) handleGetUserRentals(out, r);
    }

    /**
     * Obsługuje proces rezerwacji samochodu.
     * Zapisuje rezerwację w bazie, jeśli samochód jest dostępny w wybranym terminie.
     */
    private void handleRentRequest(RentCarRequest rentRequest, ObjectOutputStream out) throws IOException {
        RentCarResponse response;
        try {
            boolean ok = rentalsService.saveRent(
                    rentRequest.getUser(),
                    rentRequest.getCar(),
                    rentRequest.getStartDate(),
                    rentRequest.getEndDate(),
                    rentRequest.getTotalPrice()
            );
            response = ok ? new RentCarResponse(true, "Samochód wypożyczony pomyślnie!")
                    : new RentCarResponse(false, "Samochód niedostępny.");
        } catch (Exception e) {
            response = new RentCarResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Pobiera listę samochodów aktualnie wypożyczonych przez konkretnego użytkownika.
     */
    private void handleGetRentedCars(ObjectOutputStream out, GetRentedCarsRequest req) throws IOException {
        GetRentedCarsResponse response;
        try {
            List<Car> cars = rentalsService.getRentedCars(req.getUser());
            response = new GetRentedCarsResponse(true, "Pobrano wypożyczenia", cars);
        } catch (Exception e) {
            e.printStackTrace();
            response = new GetRentedCarsResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.", List.of());
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Pobiera pełną listę wszystkich wypożyczeń.
     */
    private void handleGetAllRentals(ObjectOutputStream out) throws IOException {
        GetAllRentalsResponse response;
        try {
            List<Rent> list = rentalsService.getAllRentals();

            response = new GetAllRentalsResponse(true, list);
        } catch (Exception e) {
            e.printStackTrace();
            response = new GetAllRentalsResponse(false, null);
        }

        out.writeObject(response);
        out.flush();
    }

    /**
     * Usuwa rekord wypożyczenia z bazy danych.
     */
    private void handleDeleteRental(ObjectOutputStream out, DeleteRentalRequest req) throws IOException {
        DeleteRentalResponse response;
        try {
            boolean success = rentalsService.deleteRental(req.getRentId());

            response = new DeleteRentalResponse(success);
        } catch (Exception e) {
            e.printStackTrace();
            response = new DeleteRentalResponse(false);
        }

        out.writeObject(response);
        out.flush();
    }

    /**
     * Pobiera historię wypożyczeń (obiekty Rent) dla konkretnego użytkownika.
     */
    private void handleGetUserRentals(ObjectOutputStream out, GetUserRentalsRequest req) throws IOException {
        GetUserRentalsResponse response;
        try {

            List<Rent> rentals = rentalsService.getRentalsByUserId(req.getUserId());

            response = new GetUserRentalsResponse(true, "Pobrano listę", rentals);

        } catch (Exception e) {
            e.printStackTrace();
            response = new GetUserRentalsResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.", null);
        }

        out.writeObject(response);
        out.flush();
    }
}