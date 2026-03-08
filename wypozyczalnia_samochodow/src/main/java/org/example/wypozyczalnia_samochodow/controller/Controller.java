package org.example.wypozyczalnia_samochodow.controller;

import javafx.concurrent.Task;
import javafx.scene.image.Image;
import model.Car;
import model.QaN;
import model.Rent;
import model.User;
import request.LoginResponse;
import request.SaveUserResponse;
import request.UpdateUserResponse;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

/**
 * Główny kontroler aplikacji.
 * <p>
 * Klasa ta służy do komunikacji między widokiem aplikacji a jej logiką.
 * Grupuje w jednym miejscu wszystkie funkcje systemu, takie jak logowanie,
 * zarządzanie autami czy obsługę wypożyczeń, i przekazuje je do odpowiednich
 * modułów.
 * </p>
 */
public class Controller {

    private final CarController carController = new CarController();
    private final UserController userController = new UserController();
    private final RentalController rentalController = new RentalController();
    private final FaqController faqController = new FaqController();
    private final AuthController authController = new AuthController();

    /**
     * Domyślny konstruktor. Inicjalizuje wszystkie pod-kontrolery.
     */
    public Controller() {
    }

    /**
     * Pobiera listę dostępnych (niewypożyczonych) samochodów.
     *
     * @return {@link Task} zwracający listę dostępnych aut.
     */
    public Task<List<Car>> getAvailableCarsTask() {
        return carController.getAvailableCarsTask();
    }

    /**
     * Pobiera listę wszystkich samochodów.
     *
     * @return {@link Task} zwracający pełną listę aut.
     */
    public Task<List<Car>> getAllCarsTask() {
        return carController.getAllCarsTask();
    }

    /**
     * Wyszukuje samochody na podstawie frazy.
     *
     * @param query Fraza wyszukiwania.
     * @return {@link Task} zwracający listę pasujących aut.
     */
    public Task<List<Car>> searchCarsTask(String query) {
        return carController.searchCarsTask(query);
    }

    /**
     * Usuwa samochód z bazy danych.
     *
     * @param car Obiekt samochodu do usunięcia.
     * @return {@link Task} zwracający true w przypadku sukcesu.
     */
    public Task<Boolean> deleteCarTask(Car car) {
        return carController.deleteCarTask(car);
    }

    /**
     * Dodaje nowy samochód do floty.
     *
     * @param car Obiekt samochodu z danymi.
     * @param imageFile Plik zdjęcia (może być null).
     * @return {@link Task} zwracający true w przypadku sukcesu.
     */
    public Task<Boolean> addCarTask(Car car, File imageFile) {
        return carController.addCarTask(car, imageFile);
    }

    /**
     * Aktualizuje dane istniejącego samochodu.
     *
     * @param car Obiekt samochodu ze zmienionymi danymi.
     * @return {@link Task} zwracający true w przypadku sukcesu.
     */
    public Task<Boolean> updateCarTask(Car car) {
        return carController.updateCarTask(car);
    }

    /**
     * Pobiera obrazek samochodu z serwera.
     *
     * @param imageName Nazwa pliku obrazka.
     * @return {@link Task} zwracający obiekt {@link Image}.
     */
    public Task<Image> getCarImageTask(String imageName) {
        return carController.getCarImageTask(imageName);
    }

    /**
     * Pobiera listę wszystkich użytkowników.
     *
     * @return {@link Task} zwracający listę użytkowników.
     */
    public Task<List<User>> getAllUsersTask() {
        return userController.getAllUsersTask();
    }

    /**
     * Usuwa użytkownika.
     *
     * @param user Użytkownik do usunięcia.
     * @return {@link Task} zwracający true w przypadku sukcesu.
     */
    public Task<Boolean> deleteUserTask(User user) {
        return userController.deleteUserTask(user);
    }

    /**
     * Dodaje nowego użytkownika.
     *
     * @param user Nowy użytkownik.
     * @return {@link Task} zwracający true w przypadku sukcesu.
     */
    public Task<Boolean> addUserTask(User user) {
        return userController.addUserTask(user);
    }

    /**
     * Aktualizuje dane użytkownika.
     *
     * @param user Użytkownik ze zmienionymi danymi.
     * @return {@link Task} zwracający odpowiedź z serwera.
     */
    public Task<UpdateUserResponse> updateUserTask(User user) {
        return userController.updateUserTask(user);
    }

    /**
     * Tworzy nowe wypożyczenie samochodu.
     *
     * @param user Użytkownik wypożyczający.
     * @param car  Wybrany samochód.
     * @param from Data rozpoczęcia.
     * @param to   Data zakończenia.
     * @param cost Całkowity koszt.
     * @return {@link Task} zwracający true, jeśli rezerwacja się powiodła.
     */
    public Task<Boolean> rentCarTask(User user, Car car, LocalDate from, LocalDate to, int cost) {
        return rentalController.rentCarTask(user, car, from, to, cost);
    }

    /**
     * Pobiera listę wszystkich wypożyczeń.
     *
     * @return {@link Task} zwracający listę wszystkich obiektów Rent.
     */
    public Task<List<Rent>> getAllRentalsTask() {
        return rentalController.getAllRentalsTask();
    }

    /**
     * Usuwa wpis wypożyczenia.
     *
     * @param rent Wypożyczenie do usunięcia.
     * @return {@link Task} zwracający true w przypadku sukcesu.
     */
    public Task<Boolean> deleteRentalTask(Rent rent) {
        return rentalController.deleteRentalTask(rent);
    }

    /**
     * Pobiera listę pełnych obiektów wypożyczeń dla danego użytkownika.
     *
     * @param user Użytkownik, którego wypożyczenia pobieramy.
     * @return {@link Task} zwracający listę wypożyczeń.
     */
    public Task<List<Rent>> getUserRentalsTask(User user) {
        return rentalController.getUserRentalsTask(user);
    }

    /**
     * Pobiera listę wszystkich FAQ.
     *
     * @return {@link Task} zwracający listę FAQ.
     */
    public Task<List<QaN>> getAllFaqTask() {
        return faqController.getAllFaqTask();
    }

    /**
     * Dodaje nowe pytanie i odpowiedź do bazy.
     *
     * @param faq Nowy obiekt QaN.
     * @return {@link Task} zwracający true w przypadku sukcesu.
     */
    public Task<Boolean> addFaqTask(QaN faq) {
        return faqController.addFaqTask(faq);
    }

    /**
     * Aktualizuje istniejące pytanie/odpowiedź.
     *
     * @param faq Obiekt QaN ze zmienioną treścią.
     * @return {@link Task} zwracający true w przypadku sukcesu.
     */
    public Task<Boolean> updateFaqTask(QaN faq) {
        return faqController.updateFaqTask(faq);
    }

    /**
     * Usuwa wpis z FAQ.
     *
     * @param faq Obiekt QaN do usunięcia.
     * @return {@link Task} zwracający true w przypadku sukcesu.
     */
    public Task<Boolean> deleteFaqTask(QaN faq) {
        return faqController.deleteFaqTask(faq);
    }

    /**
     * Loguje użytkownika do systemu.
     *
     * @param email Email.
     * @param password Hasło.
     * @return {@link Task} zwracający odpowiedź logowania (sukces/błąd + dane użytkownika).
     */
    public Task<LoginResponse> loginTask(String email, String password) {
        return authController.loginTask(email, password);
    }

    /**
     * Rejestruje nowego użytkownika.
     *
     * @param user Dane nowego użytkownika.
     * @return {@link Task} zwracający odpowiedź rejestracji.
     */
    public Task<SaveUserResponse> registerUserTask(User user) {
        return authController.registerUserTask(user);
    }
}