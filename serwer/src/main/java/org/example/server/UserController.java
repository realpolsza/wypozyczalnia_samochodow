package org.example.server;

import model.User;
import request.*;
import service.UserService;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;

/**
 * Kontroler serwerowy odpowiedzialny za zarządzanie użytkownikami.
 * <p>
 * Obsługuje logowanie, rejestrację, edycję danych profilowych oraz administracyjne
 * zarządzanie kontami (dodawanie, usuwanie, pobieranie listy).
 * </p>
 */
public class UserController {

    /** Serwis logiki biznesowej użytkowników. */
    private final UserService userService = new UserService();

    /**
     * Dyspozytor żądań użytkownika.
     */
    public void handle(Object req, ObjectOutputStream out) throws IOException {
        if (req instanceof LoginRequest r) handleLogin(r, out);
        else if (req instanceof SaveUserRequest r) handleSaveUser(r, out);
        else if (req instanceof GetUsersRequest) handleGetUsers(out);
        else if (req instanceof AddUserRequest r) handleAddUser(out, r);
        else if (req instanceof DeleteUserRequest r) handleDeleteUser(out, r);
        else if (req instanceof UpdateUserRequest r) handleUpdateUser(out, r);
    }

    /**
     * Obsługuje proces logowania.
     * Weryfikuje poprawność hasła i zwraca obiekt User w przypadku sukcesu.
     */
    private void handleLogin(LoginRequest req, ObjectOutputStream out) throws IOException {
        try {
            User user = userService.getUserByEmail(req.getEmail());
            LoginResponse response = (user != null && user.getPassword().equals(req.getPassword()))
                    ? new LoginResponse(true, "Zalogowano pomyślnie", user)
                    : new LoginResponse(false, "Błędny email lub hasło", null);
            out.writeObject(response);
        } catch (Exception e) {
            out.writeObject(new LoginResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.", null));
        }
        out.flush();
    }

    /**
     * Obsługuje rejestrację nowego użytkownika.
     */
    private void handleSaveUser(SaveUserRequest saveUserRequest, ObjectOutputStream out) throws IOException {
        SaveUserResponse response;
        try {
            boolean ok = userService.saveUser(saveUserRequest.getUser());
            if (ok) {
                response = new SaveUserResponse(true, "Użytkownik zapisany pomyślnie!");
            } else {
                response = new SaveUserResponse(false, "Nie udało się zapisać użytkownika.");
            }
        } catch (Exception e) {
            response = new SaveUserResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Pobiera listę wszystkich użytkowników).
     */
    private void handleGetUsers(ObjectOutputStream out) throws IOException {
        GetUsersResponse response;
        try {
            List<User> users = userService.getAllUsers();
            response = new GetUsersResponse(true, "Pobrano listę użytkowników", users);
        } catch (Exception e) {
            e.printStackTrace();
            response = new GetUsersResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.", null);
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Obsługuje dodawanie użytkownika.
     */
    private void handleAddUser(ObjectOutputStream out, AddUserRequest req) throws IOException {
        AddUserResponse response;
        try {
            boolean success = userService.saveUser(req.getUser());
            if (success) {
                response = new AddUserResponse(true, "Dodano użytkownika");
            } else {
                response = new AddUserResponse(false, "Nie udało się dodać użytkownika");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = new AddUserResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Obsługuje usuwanie użytkownika.
     */
    private void handleDeleteUser(ObjectOutputStream out, DeleteUserRequest req) throws IOException {
        DeleteUserResponse response;
        try {
            boolean success = userService.deleteUser(req.getUser());
            if (success) {
                response = new DeleteUserResponse(true, "Usunięto użytkownika");
            } else {
                response = new DeleteUserResponse(false, "Nie udało się usunąć użytkownika");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = new DeleteUserResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Obsługuje aktualizację danych użytkownika.
     */
    private void handleUpdateUser(ObjectOutputStream out, UpdateUserRequest req) throws IOException {
        UpdateUserResponse response;
        try {
            boolean success = userService.updateUser(req.getUser());
            if (success) {
                response = new UpdateUserResponse(true, "Zaktualizowano dane.");
            } else {
                response = new UpdateUserResponse(false, "Nie udało się zaktualizować danych.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = new UpdateUserResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }
        out.writeObject(response);
        out.flush();
    }
}