package org.example.wypozyczalnia_samochodow.view;

import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import model.User;
import org.controlsfx.control.textfield.CustomTextField;
import org.example.wypozyczalnia_samochodow.MainWindow;
import org.example.wypozyczalnia_samochodow.controller.Controller;
import request.UpdateUserResponse;

import java.sql.SQLException;
import java.util.Objects;

/**
 * Widok edycji danych profilowych aktualnie zalogowanego użytkownika.
 * <p>
 * Klasa ta umożliwia użytkownikowi zmianę adresu e-mail oraz hasła.
 * Zawiera logikę weryfikacji zmian:
 * <ul>
 * <li>Sprawdzanie, czy wprowadzono jakiekolwiek nowe dane,</li>
 * <li>Weryfikacja zgodności nowego hasła z jego powtórzeniem,</li>
 * <li>Asynchroniczna aktualizacja rekordu w bazie danych za pomocą {@link Task}.</li>
 * </ul>
 * Po pomyślnej aktualizacji na serwerze, lokalny obiekt użytkownika w sesji aplikacji
 * zostaje zsynchronizowany z nowymi danymi.
 * </p>
 */
public class UserEditView {

    /** Główne okno aplikacji służące do zarządzania sesją użytkownika. */
    private final MainWindow mainWindow;

    /** Kontroler pośredniczący w komunikacji sieciowej z serwerem. */
    private final Controller controller;

    /**
     * Konstruktor widoku edycji profilu.
     *
     * @param mainWindow Referencja do głównego okna aplikacji.
     */
    public UserEditView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.controller = new Controller();
    }

    /**
     * Buduje i zwraca interfejs graficzny formularza edycji danych użytkownika.
     *
     * @return Kontener {@link Parent} z formularzem edycji.
     */
    public Parent getView() throws SQLException {
        VBox vbox = new VBox();
        Text header = new Text("Edytuj swoje informacje");
        header.getStyleClass().add("subheader");

        //Konfiguracja pól tekstowych
        CustomTextField email = new CustomTextField();
        Label emailLabel = new Label("Nowy Email: ");
        email.setLeft(emailLabel);
        email.setPromptText(mainWindow.getCurrentUser().getEmail());
        email.setMaxWidth(400);


        CustomTextField password = new CustomTextField();
        Label passwordLabel = new Label("Nowe Hasło: ");
        password.setLeft(passwordLabel);
        password.setMaxWidth(400);

        CustomTextField password2 = new CustomTextField();
        Label password2Label = new Label("Powtórz hasło: ");
        password2.setLeft(password2Label);
        password2.setMaxWidth(400);

        Button saveButton = new Button("Zapisz zmiany");
        saveButton.getStyleClass().add("button-success");

        ProgressIndicator progress = new ProgressIndicator();
        progress.setVisible(false);
        progress.setMaxSize(30, 30);

        //Akcja przycisku zapisu danych
        saveButton.setOnAction(e -> {
            User currentUser = mainWindow.getCurrentUser();

            //Walidacja: Czy cokolwiek wpisano
            if (email.getText().isEmpty() && password.getText().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Brak danych", "Nie uzupełniono żadnych pól do aktualizacji danych!");
                return;
            }

            User userToUpdate = new User(
                    currentUser.getImie(),
                    currentUser.getNazwisko(),
                    currentUser.getEmail(),
                    currentUser.getPassword()
            );
            userToUpdate.setID(currentUser.getId());
            userToUpdate.setIsAdmin(currentUser.getIsAdmin());

            boolean isDataChanged = false;

            //Walidacja i przygotowanie zmiany Emailu
            if (!email.getText().isEmpty()) {
                if (!email.getText().equals(currentUser.getEmail())) {
                    userToUpdate.setEmail(email.getText());
                    isDataChanged = true;
                }
            }

            //Walidacja i przygotowanie zmiany hasła
            if (!password.getText().isEmpty()) {
                if (password2.getText().isEmpty()) {
                    showAlert(Alert.AlertType.ERROR, "Błąd", "Powtórz nowe hasło!");
                    return;
                }
                if (!Objects.equals(password.getText(), password2.getText())) {
                    showAlert(Alert.AlertType.ERROR, "Błąd", "Podane hasła nie są identyczne!");
                    return;
                }
                userToUpdate.setPassword(password.getText());
                isDataChanged = true;
            }

            if (!isDataChanged) {
                showAlert(Alert.AlertType.INFORMATION, "Informacja", "Nie wprowadzono żadnych zmian względem obecnych danych.");
                return;
            }

            saveButton.setDisable(true);
            progress.setVisible(true);

            Task<UpdateUserResponse> task = controller.updateUserTask(userToUpdate);

            task.setOnSucceeded(ev -> {
                saveButton.setDisable(false);
                progress.setVisible(false);
                UpdateUserResponse response = task.getValue();

                if (response != null && response.isSuccess()) {
                    //Aktualizacja lokalnego obiektu sesji po sukcesie
                    currentUser.setEmail(userToUpdate.getEmail());
                    currentUser.setPassword(userToUpdate.getPassword());

                    //Odświeżenie pól formularza
                    email.setPromptText(currentUser.getEmail());
                    email.clear();
                    password.clear();
                    password2.clear();

                    showAlert(Alert.AlertType.INFORMATION, "Sukces", "Zapisano zmiany!");
                } else {
                    showAlert(Alert.AlertType.ERROR, "Błąd", "Wystąpił błąd podczas aktualizacji danych.",
                            response != null ? response.getMessage() : "Nieznany błąd");
                }
            });

            task.setOnFailed(ev -> {
                saveButton.setDisable(false);
                progress.setVisible(false);
                showAlert(Alert.AlertType.ERROR, "Błąd sieci", "Nie udało się połączyć z serwerem!", "Spróbuj ponownie później.");
            });

            new Thread(task).start();
        });

        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(20);
        vbox.getChildren().addAll(header, email, password, password2, saveButton, progress);

        return vbox;
    }

    /**
     * Pomocnicza metoda do wyświetlania prostych alertów.
     */
    private void showAlert(Alert.AlertType type, String title, String header) {
        showAlert(type, title, header, null);
    }

    /**
     *  Metoda do wyświetlania komunikatów dialogowych.
     *
     * @param type    Typ alertu (np. ERROR, INFORMATION).
     * @param title   Tytuł okna.
     * @param header  Nagłówek wiadomości.
     * @param content Szczegółowa treść błędu lub informacji.
     */
    private void showAlert(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}