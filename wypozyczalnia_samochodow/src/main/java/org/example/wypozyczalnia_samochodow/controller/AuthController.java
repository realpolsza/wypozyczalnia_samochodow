package org.example.wypozyczalnia_samochodow.controller;

import javafx.concurrent.Task;
import model.User;
import network.Client;
import request.*;

/**
 * Kontroler odpowiedzialny za procesy logowania i rejestracji użytkowników.
 * <p>
 * Klasa ta służy jako warstwa pośrednia między widokiem a warstwą sieciową.
 * Wszystkie operacje sieciowe są pakowane w obiekty {@link Task},
 * co pozwala na ich asynchroniczne wykonanie bez blokowania głównego wątku interfejsu.
 * </p>
 */
public class AuthController {

    /**
     * Domyślny konstruktor kontrolera.
     */
    public AuthController() {
    }

    /**
     * Tworzy asynchroniczne zadanie logowania użytkownika.
     * <p>
     * Metoda nawiązuje połączenie z serwerem, wysyła dane logowania i oczekuje na odpowiedź.
     * </p>
     *
     * @param email    Adres email użytkownika (login).
     * @param password Hasło użytkownika.
     * @return Obiekt {@link Task} zwracający {@link LoginResponse}, który zawiera wynik logowania
     * oraz (w przypadku sukcesu) obiekt zalogowanego użytkownika.
     */
    public Task<LoginResponse> loginTask(String email, String password) {
        return new Task<>() {
            @Override
            protected LoginResponse call() throws Exception {
                Client client = new Client();
                return (LoginResponse) client.sendRequest(new LoginRequest(email, password));
            }
        };
    }

    /**
     * Tworzy asynchroniczne zadanie rejestracji nowego użytkownika.
     * <p>
     * Metoda wysyła obiekt nowego użytkownika do serwera w celu zapisania go w bazie danych.
     * </p>
     *
     * @param user Obiekt {@link User} zawierający dane wymagane do rejestracji (imię, nazwisko, email, hasło).
     * @return Obiekt {@link Task} zwracający {@link SaveUserResponse}, który informuje o powodzeniu
     * lub niepowodzeniu operacji utworzenia konta.
     */
    public Task<SaveUserResponse> registerUserTask(User user) {
        return new Task<>() {
            @Override
            protected SaveUserResponse call() throws Exception {
                Client client = new Client();
                return (SaveUserResponse) client.sendRequest(new SaveUserRequest(user));
            }
        };
    }
}