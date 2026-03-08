package org.example.wypozyczalnia_samochodow.view;

import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.User;
import org.example.wypozyczalnia_samochodow.MainWindow;
import org.example.wypozyczalnia_samochodow.controller.Controller;
import request.SaveUserResponse;

import java.util.Objects;

/**
 * Widok rejestracji nowego użytkownika.
 * <p>
 * Klasa odpowiada za zbieranie danych od nowego klienta i przesyłanie ich do serwera.
 * Zawiera logikę walidacji po stronie klienta:
 * <ul>
 * <li>Sprawdzanie kompletności wszystkich pól,</li>
 * <li>Weryfikacja poprawności formatu adresu e-mail,</li>
 * <li>Wymuszanie minimalnej długości hasła (min. 8 znaków),</li>
 * <li>Porównywanie hasła z polem powtórzenia hasła.</li>
 * </ul>
 * Rejestracja odbywa się asynchronicznie, co pozwala uniknąć zablokowania interfejsu.
 */
public class RegistrationView {

    /** Główne okno aplikacji służące do nawigacji po rejestracji. */
    private final MainWindow mainWindow;

    /** Kontroler pośredniczący w wysyłaniu żądania rejestracji do serwera. */
    private final Controller controller;

    /**
     * Konstruktor widoku rejestracji.
     *
     * @param mainWindow Referencja do głównego okna aplikacji.
     */
    public RegistrationView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.controller = new Controller();
    }

    /**
     * Buduje i zwraca interfejs graficzny formularza rejestracji.
     * <p>
     * Metoda konfiguruje wszystkie pola tekstowe oraz przycisk rejestracji
     * W przypadku sukcesu użytkownik jest automatycznie przekierowywany
     * do widoku logowania.
     * </p>
     *
     * @return Kontener {@link Parent} z formularzem rejestracyjnym.
     */
    public Parent getView() {

        VBox vbox = new VBox(10);
        vbox.setAlignment(Pos.CENTER);

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setVgap(10);
        gridPane.setHgap(10);

        //Pola tekstowe formularza
        TextField nameField = new TextField();
        TextField surnameField = new TextField();
        TextField mailField = new TextField();
        PasswordField passwordField = new PasswordField();
        PasswordField passwordField2 = new PasswordField();

        Button createButton = new Button("Utwórz konto");

        //Wskaźnik postępu
        ProgressIndicator progress = new ProgressIndicator();
        progress.setVisible(false);
        progress.setMaxSize(30, 30);

        gridPane.add(new Label("Imie:"), 0, 0);
        gridPane.add(nameField, 1, 0);

        gridPane.add(new Label("Nazwisko:"), 0, 1);
        gridPane.add(surnameField, 1, 1);

        gridPane.add(new Label("E-mail:"), 0, 2);
        gridPane.add(mailField, 1, 2);

        gridPane.add(new Label("Hasło:"), 0, 3);
        gridPane.add(passwordField, 1, 3);

        gridPane.add(new Label("Powtórz hasło:"), 0, 4);
        gridPane.add(passwordField2, 1, 4);

        vbox.getChildren().addAll(gridPane, createButton, progress);

        //Akcja przycisku rejestracji
        createButton.setOnAction(e -> {

            //Walidacja: Czy pola są puste
            if (isAnyFieldEmpty(nameField, surnameField, mailField, passwordField, passwordField2)) {
                showAlert(Alert.AlertType.WARNING, "Formularz", "Nie uzupełniono w pełni formularza!");
                return;
            }

            //Walidacja: Format E-mail (obecność znaku @)
            if (!mailField.getText().contains("@")) {
                showAlert(Alert.AlertType.WARNING, "Błąd e-mail", "Podany adres e-mail jest nieprawidłowy!");
                return;
            }

            //Walidacja: Długość hasła (min. 8 znaków)
            if (passwordField.getText().length() < 8) {
                showAlert(Alert.AlertType.WARNING, "Słabe hasło", "Hasło musi mieć co najmniej 8 znaków!");
                return;
            }

            //Walidacja: Zgodność haseł
            if (!Objects.equals(passwordField.getText(), passwordField2.getText())) {
                showAlert(Alert.AlertType.ERROR, "Hasło", "Podane hasła nie są identyczne!");
                return;
            }

            //Przygotowanie obiektu użytkownika
            User newUser = new User(
                    nameField.getText().trim(),
                    surnameField.getText().trim(),
                    mailField.getText().trim(),
                    passwordField.getText()
            );
            newUser.setIsAdmin(false); //Domyślnie nowy użytkownik nie jest adminem

            createButton.setDisable(true);
            progress.setVisible(true);

            Task<SaveUserResponse> task = controller.registerUserTask(newUser);

            task.setOnSucceeded(ev -> {
                progress.setVisible(false);
                createButton.setDisable(false);

                SaveUserResponse response = task.getValue();

                if (response != null && response.isSuccess()) {
                    showAlert(Alert.AlertType.INFORMATION, "Sukces", "Poprawnie zarejestrowano!");
                    mainWindow.showLoginView();
                } else {
                    String komunikatSerwera = (response != null) ? response.getMessage() : "Nieznany błąd";
                    showAlert(Alert.AlertType.ERROR, "Błąd", komunikatSerwera);
                }
            });

            task.setOnFailed(ev -> {
                progress.setVisible(false);
                createButton.setDisable(false);
                showAlert(Alert.AlertType.ERROR, "Błąd sieci", "Błąd połączenia z serwerem!");
            });

            new Thread(task).start();
        });

        return vbox;
    }

    /**
     * Sprawdza, czy którekolwiek z przekazanych pól tekstowych jest puste.
     */
    private boolean isAnyFieldEmpty(TextInputControl... fields) {
        for (TextInputControl field : fields) {
            if (field.getText() == null || field.getText().trim().isEmpty()) {
                return true;
            }
        }
        return false;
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