package org.example.wypozyczalnia_samochodow.view;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import model.Rent;
import org.example.wypozyczalnia_samochodow.controller.Controller;

import java.util.List;

/**
 * Widok panelu administracyjnego do zarządzania wszystkimi wypożyczeniami w systemie.
 * <p>
 * Klasa ta dostarcza administratorowi zestawienie wszystkich wypożyczeń. Pozwala na:
 * <ul>
 * <li>Podgląd szczegółów wypożyczeń (kto, jakie auto, w jakim terminie i za ile),</li>
 * <li>Usuwanie (anulowanie) wypożyczeń z bazy danych.</li>
 * </ul>
 * </p>
 */
public class AdminRentalsView {

    /** Kontroler obsługujący komunikację z serwerem. */
    private final Controller controller;

    /** Obserwowalna lista przechowująca dane o wypożyczeniach wyświetlane w tabeli. */
    private final ObservableList<Rent> rentals;

    /**
     * Konstruktor widoku administracyjnego wypożyczeń.
     * Inicjalizuje kontroler oraz listę transakcji.
     */
    public AdminRentalsView() {
        this.controller = new Controller();
        this.rentals = FXCollections.observableArrayList();
    }

    /**
     * Buduje i zwraca interfejs graficzny panelu zarządzania wypożyczeniami.
     * <p>
     * Tworzy i konfiguruje tabelę, w tym kolumny niestandardowe,
     * które pobierają dane ze struktur modelu.
     * </p>
     *
     * @return Kontener {@link Parent} z kompletnym układem panelu zarządznia wypożyczeniami.
     */
    public Parent getView() {
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.getStyleClass().add("padded-container");

        TableView<Rent> tableView = new TableView<>();
        tableView.setEditable(false);
        tableView.setItems(rentals);

        //Konfiguracja kolumn

        TableColumn<Rent, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Rent, String> userCol = new TableColumn<>("Użytkownik");
        userCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getUser().getEmail())
        );

        TableColumn<Rent, String> carCol = new TableColumn<>("Samochód");
        carCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getCar().getBrand() + " " + cellData.getValue().getCar().getModel())
        );

        TableColumn<Rent, String> dateStartCol = new TableColumn<>("Data Od");
        dateStartCol.setCellValueFactory(new PropertyValueFactory<>("dateStart"));

        TableColumn<Rent, String> dateEndCol = new TableColumn<>("Data Do");
        dateEndCol.setCellValueFactory(new PropertyValueFactory<>("dateEnd"));

        TableColumn<Rent, Integer> priceCol = new TableColumn<>("Cena (PLN)");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));

        tableView.setPrefHeight(400);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableView.getColumns().addAll(idCol, userCol, carCol, dateStartCol, dateEndCol, priceCol);

        Button deleteButton = new Button("Usuń zaznaczone wypożyczenie");
        deleteButton.getStyleClass().add("button-delete");

        //Akcja przycisku usuwania
        deleteButton.setOnAction(e -> {
            Rent selectedRent = tableView.getSelectionModel().getSelectedItem();
            if (selectedRent != null) {
                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                        "Czy na pewno chcesz usunąć wypożyczenie ID: " + selectedRent.getId() + "?\nTej operacji nie można cofnąć.",
                        ButtonType.YES, ButtonType.NO);

                confirm.showAndWait();
                if (confirm.getResult() == ButtonType.YES) {
                    deleteRental(selectedRent);
                }
            } else {
                showAlert(Alert.AlertType.WARNING, "Brak wyboru", "Zaznacz wypożyczenie do usunięcia.");
            }
        });

        Label title = new Label("Zarządzanie Wypożyczeniami");
        title.getStyleClass().add("admin-title");

        Label infoLabel = new Label("Kliknij w rekord aby wybrać wypożyczenie do usunięcia.");
        infoLabel.getStyleClass().add("info-label");

        vbox.getChildren().addAll(title, infoLabel, tableView, deleteButton);

        loadData();

        return vbox;
    }

    /**
     * Asynchronicznie pobiera listę wszystkich wypożyczeń z serwera.
     */
    private void loadData() {
        Task<List<Rent>> task = controller.getAllRentalsTask();

        task.setOnSucceeded(e -> {
            if (task.getValue() != null) {
                rentals.setAll(task.getValue());
            }
        });

        task.setOnFailed(e -> {
            showAlert(Alert.AlertType.ERROR, "Błąd", "Nie udało się pobrać listy wypożyczeń.");
        });

        new Thread(task).start();
    }

    /**
     * Usuwa rekord wypożyczenia z bazy danych.
     *
     * @param rent Obiekt wypożyczenia do usunięcia.
     */
    private void deleteRental(Rent rent) {
        Task<Boolean> task = controller.deleteRentalTask(rent);

        task.setOnSucceeded(e -> {
            if (task.getValue()) {
                rentals.remove(rent);
                showAlert(Alert.AlertType.INFORMATION, "Sukces", "Wypożyczenie zostało usunięte.");
            } else {
                showAlert(Alert.AlertType.ERROR, "Błąd", "Nie udało się usunąć wypożyczenia.");
            }
        });

        task.setOnFailed(e -> {
            showAlert(Alert.AlertType.ERROR, "Błąd", "Błąd połączenia z serwerem.");
        });

        new Thread(task).start();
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