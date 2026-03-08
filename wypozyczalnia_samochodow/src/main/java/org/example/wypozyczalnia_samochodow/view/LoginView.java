package org.example.wypozyczalnia_samochodow.view;

import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.wypozyczalnia_samochodow.MainWindow;
import model.User;
import org.example.wypozyczalnia_samochodow.controller.Controller;
import request.LoginResponse;

/**
 * Widok panelu logowania użytkownika.
 * <p>
 * Klasa odpowiada za pobieranie od użytkownika emailu i hasła oraz
 * komunikację z serwerem w celu uwierzytelnienia. Główne zadania klasy to:
 * <ul>
 * <li>Wstępna walidacja pól (sprawdzanie czy nie są puste),</li>
 * <li>Obsługa asynchronicznego procesu logowania,</li>
 * <li>Aktualizacja globalnego stanu aplikacji po zalogowaniu.</li>
 * </ul>
 * </p>
 */
public class LoginView {

    /** Główne okno aplikacji służące do zarządzania nawigacją. */
    private final MainWindow mainWindow;

    /** Kontroler pośredniczący w wysyłaniu żądań uwierzytelniających do serwera. */
    private final Controller controller;

    /**
     * Konstruktor widoku logowania.
     *
     * @param mainWindow Referencja do głównego okna aplikacji.
     */
    public LoginView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.controller = new Controller();
    }

    /**
     * Tworzy i zwraca interfejs graficzny formularza logowania.
     * <p>
     * </p>
     *
     * @return Kontener {@link Parent} zawierający formularz logowania.
     */
    public Parent getView() {

        VBox vbox = new VBox(10);
        vbox.setAlignment(Pos.CENTER);

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        HBox hbox = new HBox(10);
        hbox.setAlignment(Pos.CENTER);

        //Komponenty formularza
        Label loginLabel = new Label("Login:");
        TextField loginField = new TextField();
        loginField.setPromptText("Wpisz email");
        loginField.setPrefWidth(200);

        Label passwordLabel = new Label("Hasło:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Wpisz hasło");
        passwordField.setPrefWidth(200);

        Button zalogujButton = new Button("Zaloguj");
        Button rejestracjaButton = new Button("Rejestracja...");

        //Wskaźnik postępu
        ProgressIndicator progress = new ProgressIndicator();
        progress.setVisible(false);
        progress.setMaxSize(30, 30);

        gridPane.add(loginLabel, 0, 0);
        gridPane.add(loginField, 1, 0);
        gridPane.add(passwordLabel, 0, 1);
        gridPane.add(passwordField, 1, 1);

        hbox.getChildren().addAll(zalogujButton, rejestracjaButton);
        vbox.getChildren().addAll(gridPane, hbox, progress);

        //Akcja przycisku logowania
        zalogujButton.setOnAction(e -> {
            String enteredEmail = loginField.getText().trim();
            String enteredPassword = passwordField.getText();

            //Walidacja
            if (enteredEmail.isEmpty() || enteredPassword.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Błąd", "Pola nie mogą być puste.");
                return;
            }

            zalogujButton.setDisable(true);
            rejestracjaButton.setDisable(true);
            progress.setVisible(true);
            loginField.setDisable(true);
            passwordField.setDisable(true);

            Task<LoginResponse> loginTask = controller.loginTask(enteredEmail, enteredPassword);

            loginTask.setOnSucceeded(event -> {
                progress.setVisible(false);
                zalogujButton.setDisable(false);
                rejestracjaButton.setDisable(false);
                loginField.setDisable(false);
                passwordField.setDisable(false);

                LoginResponse response = loginTask.getValue();

                if (response != null && response.isSuccess()) {
                    User loggedUser = response.getUser();
                    showAlert(Alert.AlertType.INFORMATION, "Sukces", "Witaj, " + loggedUser.getImie() + "!");

                    mainWindow.setCurrentUser(loggedUser);

                    if (loggedUser.getIsAdmin()) {
                        mainWindow.getPanelButton().setDisable(false);
                        mainWindow.getPanelButton().setVisible(true);
                    }

                    mainWindow.showAccountView();

                } else {
                    String msg = (response != null) ? response.getMessage() : "Błąd logowania";
                    showAlert(Alert.AlertType.ERROR, "Błąd logowania", msg);
                }
            });

            loginTask.setOnFailed(event -> {
                progress.setVisible(false);
                zalogujButton.setDisable(false);
                rejestracjaButton.setDisable(false);
                loginField.setDisable(false);
                passwordField.setDisable(false);

                showAlert(Alert.AlertType.ERROR, "Błąd sieci", "Nie udało się połączyć z serwerem. Spróbuj ponownie później.");
            });


            new Thread(loginTask).start();
        });


        rejestracjaButton.setOnAction(e -> mainWindow.showRegistrationView());

        return vbox;
    }

    /**
     * Metoda pomocnicza do wyświetlania okna dialogowego z komunikatem dla użytkownika.
     *
     * @param type    Typ alertu.
     * @param title   Tytuł okna.
     * @param content Treść wiadomości.
     */
    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.show();
    }
}