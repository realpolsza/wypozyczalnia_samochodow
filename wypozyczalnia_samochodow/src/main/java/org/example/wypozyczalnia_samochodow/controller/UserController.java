package org.example.wypozyczalnia_samochodow.controller;

import javafx.concurrent.Task;
import model.User;
import network.Client;
import request.*;
import java.util.Collections;
import java.util.List;

/**
 * Kontroler odpowiedzialny za zarządzanie użytkownikami.
 * <p>
 * Klasa ta umożliwia wykonywanie operacji CRUD (Create, Read, Update, Delete) na użytkownikach.
 * </p>
 */
public class UserController {

    /**
     * Domyślny konstruktor kontrolera użytkowników.
     */
    public UserController() {
    }

    /**
     * Pobiera listę wszystkich użytkowników zarejestrowanych w systemie.
     *
     * @return {@link Task} zwracający listę obiektów {@link User}.
     */
    public Task<List<User>> getAllUsersTask() {
        return new Task<>() {
            @Override
            protected List<User> call() throws Exception {
                Client client = new Client();
                GetUsersResponse response = (GetUsersResponse) client.sendRequest(new GetUsersRequest());
                return (response != null && response.isSuccess()) ? response.getUsers() : Collections.emptyList();
            }
        };
    }

    /**
     * Usuwa wybranego użytkownika z systemu.
     *
     * @param user Obiekt użytkownika do usunięcia.
     * @return {@link Task} zwracający true, jeśli operacja usuwania zakończyła się sukcesem.
     */
    public Task<Boolean> deleteUserTask(User user) {
        return new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                Client client = new Client();
                DeleteUserResponse response = (DeleteUserResponse) client.sendRequest(new DeleteUserRequest(user));
                return response != null && response.isSuccess();
            }
        };
    }

    /**
     * Dodaje nowego użytkownika do systemu.
     *
     * @param user Obiekt {@link User} z danymi nowego konta.
     * @return {@link Task} zwracający true, jeśli dodawanie powiodło się.
     */
    public Task<Boolean> addUserTask(User user) {
        return new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                Client client = new Client();
                AddUserResponse response = (AddUserResponse) client.sendRequest(new AddUserRequest(user));
                return response != null && response.isSuccess();
            }
        };
    }

    /**
     * Aktualizuje dane istniejącego użytkownika.
     *
     * @param user Obiekt {@link User} z zaktualizowanymi danymi.
     * @return {@link Task} zwracający obiekt {@link UpdateUserResponse},
     * który zawiera informację o sukcesie.
     */
    public Task<UpdateUserResponse> updateUserTask(User user) {
        return new Task<>() {
            @Override
            protected UpdateUserResponse call() throws Exception {
                Client client = new Client();
                return (UpdateUserResponse) client.sendRequest(new UpdateUserRequest(user));
            }
        };
    }
}