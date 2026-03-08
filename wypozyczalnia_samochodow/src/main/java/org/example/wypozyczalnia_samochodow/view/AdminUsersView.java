package org.example.wypozyczalnia_samochodow.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.converter.BooleanStringConverter;
import model.User;
import org.controlsfx.control.textfield.CustomTextField;
import org.example.wypozyczalnia_samochodow.controller.Controller;
import request.UpdateUserResponse;

import java.util.List;

/**
 * Widok panelu administracyjnego służący do zarządzania bazą użytkowników.
 * <p>
 * Klasa udostępnia funkcjonalność pełnego zarządzania kontami (CRUD):
 * <ul>
 * <li>Wyświetlanie listy wszystkich użytkowników w tabeli,</li>
 * <li>Edycja danych osobowych i haseł bezpośrednio w komórkach,</li>
 * <li>Zmiana uprawnień za pomocą list rozwijanych w tabeli,</li>
 * <li>Usuwanie kont użytkowników,</li>
 * <li>Dodawanie nowych użytkowników poprzez formlarz.</li>
 * </ul>
 * Wszystkie operacje komunikują się z serwerem asynchronicznie, co gwarantuje responsywność interfejsu.
 * </p>
 */
public class AdminUsersView {

    /** Kontroler główny obsługujący żądania do serwera. */
    private final Controller controller;

    /** Obserwowalna lista użytkowników zsynchronizowana z widokiem tabeli. */
    private final ObservableList<User> users;

    /**
     * Konstruktor widoku zarządzania użytkownikami.
     * Inicjalizuje kontroler oraz strukturę danych dla tabeli.
     */
    public AdminUsersView() {
        this.controller = new Controller();
        this.users = FXCollections.observableArrayList();
    }

    /**
     * Buduje i zwraca interfejs graficzny panelu zarządzania użytkownikami.
     *
     * @return Kontener {@link Parent} zawierający kompletny widok panelu.
     */
    public Parent getView() {
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.getStyleClass().add("padded-container");

        TableView<User> tableView = new TableView<>();
        tableView.setEditable(true);
        tableView.setItems(users);

        //Konfiguracja kolumn

        TableColumn<User, Integer> userIDCol = new TableColumn<>("ID");
        userIDCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<User, String> userNameCol = new TableColumn<>("Imię");
        userNameCol.setCellValueFactory(new PropertyValueFactory<>("imie"));
        userNameCol.setCellFactory(TextFieldTableCell.forTableColumn());
        userNameCol.setOnEditCommit(event -> {
            User user = event.getRowValue();
            user.setImie(event.getNewValue());
            updateUserOnServer(user);
        });

        TableColumn<User, String> userSurnameCol = new TableColumn<>("Nazwisko");
        userSurnameCol.setCellValueFactory(new PropertyValueFactory<>("nazwisko"));
        userSurnameCol.setCellFactory(TextFieldTableCell.forTableColumn());
        userSurnameCol.setOnEditCommit(event -> {
            User user = event.getRowValue();
            user.setNazwisko(event.getNewValue());
            updateUserOnServer(user);
        });

        TableColumn<User, String> userEmailCol = new TableColumn<>("Email");
        userEmailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        userEmailCol.setCellFactory(TextFieldTableCell.forTableColumn());
        userEmailCol.setOnEditCommit(event -> {
            User user = event.getRowValue();
            user.setEmail(event.getNewValue());
            updateUserOnServer(user);
        });

        TableColumn<User, String> userPasswordCol = new TableColumn<>("Hasło");
        userPasswordCol.setCellValueFactory(new PropertyValueFactory<>("password"));
        userPasswordCol.setCellFactory(TextFieldTableCell.forTableColumn());
        userPasswordCol.setOnEditCommit(event -> {
            User user = event.getRowValue();
            user.setPassword(event.getNewValue());
            updateUserOnServer(user);
        });

        TableColumn<User, Boolean> userIsAdminCol = new TableColumn<>("Admin");
        userIsAdminCol.setCellValueFactory(new PropertyValueFactory<>("isAdmin"));
        userIsAdminCol.setCellFactory(ComboBoxTableCell.forTableColumn(new BooleanStringConverter(), true, false));
        userIsAdminCol.setOnEditCommit(event -> {
            User user = event.getRowValue();
            user.setIsAdmin(event.getNewValue());
            updateUserOnServer(user);
        });

        tableView.setPrefHeight(400);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableView.getColumns().addAll(userIDCol, userNameCol, userSurnameCol, userEmailCol, userPasswordCol, userIsAdminCol);

        Button deleteButton = new Button("Usuń zaznaczonego użytkownika");
        deleteButton.getStyleClass().add("button-delete");

        //Akcja przycisku usuwania
        deleteButton.setOnAction(e -> {
            User selected = tableView.getSelectionModel().getSelectedItem();

            if (selected == null) {
                showAlert(Alert.AlertType.WARNING, "Brak wyboru", "Zaznacz użytkownika do usunięcia.");
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Czy na pewno usunąć użytkownika: " + selected.getEmail() + "?",
                    ButtonType.YES, ButtonType.NO);
            confirm.showAndWait();

            if (confirm.getResult() != ButtonType.YES) return;

            deleteButton.setDisable(true);

            Task<Boolean> task = controller.deleteUserTask(selected);

            task.setOnSucceeded(ev -> {
                deleteButton.setDisable(false);
                if (task.getValue()) {
                    users.remove(selected);
                    showAlert(Alert.AlertType.INFORMATION, "Sukces", "Usunięto użytkownika.");
                } else {
                    showAlert(Alert.AlertType.ERROR, "Błąd", "Nie udało się usunąć użytkownika.");
                }
            });

            task.setOnFailed(ev -> {
                deleteButton.setDisable(false);
                showAlert(Alert.AlertType.ERROR, "Błąd sieci", "Nie udało się połączyć z serwerem.");
            });

            new Thread(task).start();
        });

        Label title = new Label("Zarządzanie Użytkownikami");
        title.getStyleClass().add("admin-title");

        Label infoLabel = new Label("Kliknij dwukrotnie w komórkę, aby edytować. Naciśnij Enter, aby zapisać.");
        infoLabel.getStyleClass().add("info-label");

        HBox addBox = createAddUserBox();

        vbox.getChildren().addAll(title, infoLabel, tableView, deleteButton, new Separator(), addBox);

        loadData();

        return vbox;
    }

    /**
     * Wysyła zaktualizowane dane użytkownika na serwer po edycji w tabeli.
     * <p>
     * Po otrzymaniu odpowiedzi odświeża dane, aby upewnić się, że widok jest zgodny z bazą.
     * </p>
     *
     * @param user Obiekt użytkownika ze zmodyfikowanymi polami.
     */
    private void updateUserOnServer(User user) {
        Task<UpdateUserResponse> task = controller.updateUserTask(user);

        task.setOnSucceeded(e -> {
            UpdateUserResponse response = task.getValue();
            if (response != null && response.isSuccess()) {
                showAlert(Alert.AlertType.INFORMATION, "Sukces", "Zaktualizowano dane użytkownika (ID: " + user.getId() + ").");
            } else {
                showAlert(Alert.AlertType.ERROR, "Błąd zapisu", "Serwer odrzucił zmiany.");
                loadData();
            }
        });

        task.setOnFailed(e -> {
            showAlert(Alert.AlertType.ERROR, "Błąd sieci", "Nie udało się połączyć z serwerem.");
            loadData();
        });

        new Thread(task).start();
    }

    /**
     * Pobiera asynchronicznie listę wszystkich użytkowników z serwera i aktualizuje tabelę.
     */
    private void loadData() {
        Task<List<User>> task = controller.getAllUsersTask();
        task.setOnSucceeded(e -> {
            if (task.getValue() != null) {
                users.setAll(task.getValue());
            }
        });
        new Thread(task).start();
    }

    /**
     * Tworzy formularz dodawania nowego użytkownika.
     *
     * @return Kontener {@link HBox} zawierający pola tekstowe i przycisk dodawania.
     */
    private HBox createAddUserBox() {
        CustomTextField name = new CustomTextField(); name.setPromptText("Imię");
        CustomTextField surname = new CustomTextField(); surname.setPromptText("Nazwisko");
        CustomTextField email = new CustomTextField(); email.setPromptText("Email");
        CustomTextField password = new CustomTextField(); password.setPromptText("Hasło");
        CheckBox isAdmin = new CheckBox("Admin?");
        isAdmin.setStyle("-fx-text-fill: white;");
        Button addBtn = new Button("Dodaj");
        addBtn.getStyleClass().add("button-success");

        addBtn.setOnAction(e -> {
            if (name.getText().isEmpty() || surname.getText().isEmpty() ||
                    email.getText().isEmpty() || password.getText().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Błąd", "Wypełnij wszystkie pola!");
                return;
            }

            User u = new User(name.getText(), surname.getText(), email.getText(), password.getText());
            u.setIsAdmin(isAdmin.isSelected());

            addBtn.setDisable(true);
            Task<Boolean> t = controller.addUserTask(u);

            t.setOnSucceeded(ev -> {
                addBtn.setDisable(false);
                if(t.getValue()) {
                    loadData();
                    name.clear(); surname.clear(); email.clear(); password.clear();
                    showAlert(Alert.AlertType.INFORMATION, "Sukces", "Dodano nowego użytkownika.");
                } else {
                    showAlert(Alert.AlertType.ERROR, "Błąd", "Nie udało się dodać użytkownika.");
                }
            });

            t.setOnFailed(ev -> {
                addBtn.setDisable(false);
                showAlert(Alert.AlertType.ERROR, "Błąd sieci", "Błąd połączenia z serwerem.");
            });

            new Thread(t).start();
        });

        HBox box = new HBox(10, name, surname, email, password, isAdmin, addBtn);
        box.setAlignment(Pos.CENTER);
        return box;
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