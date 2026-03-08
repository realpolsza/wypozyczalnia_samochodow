package org.example.server;

import org.example.server.FaqController;
import org.example.server.UserController;
import org.example.server.CarController;
import org.example.server.RentController;

import request.*;
import java.io.ObjectOutputStream;
import java.io.IOException;

/**
 * Główny dyspozytor żądań na serwerze.
 * <p>
 * Klasa ta odbiera ogólny obiekt żądania, analizuje jego typ (w tym przypadku klasę)
 * i przekazuje go do wyspecjalizowanego kontrolera ({@link UserController}, {@link CarController}, itd.).
 * </p>
 */
public class RequestDispatcher {
    //Instancje poszczególnych kontrolerów
    private final UserController userController = new UserController();
    private final CarController carController = new CarController();
    private final RentController rentController = new RentController();
    private final FaqController faqController = new FaqController();

    /**
     * Rozdziela żądanie do odpowiedniego kontrolera na podstawie typu obiektu {@code obj}.
     *
     * @param obj Obiekt żądania (Request).
     * @param out Strumień wyjściowy do klienta.
     * @throws IOException Błąd komunikacji.
     */
    public void dispatch(Object obj, ObjectOutputStream out) throws IOException {
        if (obj instanceof LoginRequest || obj instanceof SaveUserRequest ||
                obj instanceof GetUsersRequest || obj instanceof AddUserRequest ||
                obj instanceof DeleteUserRequest || obj instanceof UpdateUserRequest) {

            userController.handle(obj, out);

        } else if (obj instanceof GetAvailableCarsRequest || obj instanceof AddCarRequest ||
                obj instanceof DeleteCarRequest || obj instanceof FindCarsRequest ||
                obj instanceof GetAllCarsRequest || obj instanceof UpdateCarRequest ||
                obj instanceof GetCarImageRequest) {

            carController.handle(obj, out);

        } else if (obj instanceof RentCarRequest || obj instanceof GetRentedCarsRequest ||
                obj instanceof GetAllRentalsRequest || obj instanceof DeleteRentalRequest ||
                obj instanceof GetUserRentalsRequest) {


            rentController.handle(obj, out);

        } else if (obj instanceof GetAllFaqRequest || obj instanceof AddFaqRequest ||
                obj instanceof UpdateFaqRequest || obj instanceof DeleteFaqRequest ||
                obj instanceof GetFAQRequest) {

            faqController.handle(obj, out);

        } else {
            System.out.println("Nieznany typ żądania: " + obj.getClass());
        }
    }
}