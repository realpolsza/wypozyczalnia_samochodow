package org.example.wypozyczalnia_samochodow.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.QaN;
import org.example.wypozyczalnia_samochodow.controller.Controller;

import java.util.List;

/**
 * Widok panelu administracyjnego do zarządzania sekcją FAQ.
 * <p>
 * Klasa udostępnia interfejs do pełnego zarządzania bazą pytań i odpowiedzi:
 * <ul>
 * <li>Wyświetlanie wszystkich wpisów FAQ w tabeli,</li>
 * <li>Szybka edycja pytań i odpowiedzi bezpośrednio w komórkach tabeli,</li>
 * <li>Usuwanie wybranych rekordów,</li>
 * <li>Dodawanie nowych par pytanie-odpowiedź poprzez formularz.</li>
 * </ul>
 * Wszystkie akcje komunikują się z serwerem asynchronicznie za pomocą wątków,
 * co zapobiega zawieszaniu się interfejsu graficznego.
 * </p>
 */
public class AdminFaqView {

    /** Kontroler pośredniczący w komunikacji z serwerem. */
    private final Controller controller;

    /** Lista obserwowalna przechowująca dane FAQ. */
    private final ObservableList<QaN> faqList;

    /**
     * Konstruktor widoku administracyjnego FAQ.
     * Inicjalizuje kontroler oraz pustą listę obserwowalną.
     */
    public AdminFaqView() {
        this.controller = new Controller();
        this.faqList = FXCollections.observableArrayList();
    }

    /**
     * Buduje i zwraca główny układ graficzny panelu zarządzania FAQ.
     * <p>
     * Tworzy i konfiguruje tabelę {@link TableView} z możliwością edycji pól
     * oraz przyciski i pola formularza.
     * </p>
     *
     * r@return Kontene {@link Parent} z kompletnym widokiem panelu administratora.
     */
    public Parent getView() {
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.getStyleClass().add("padded-container");

        Label title = new Label("Zarządzanie FAQ");
        title.getStyleClass().add("admin-title");

        TableView<QaN> tableView = new TableView<>();
        tableView.setEditable(true);
        tableView.setItems(faqList);

        //Konfiguracja kolumn

        TableColumn<QaN, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(50);

        TableColumn<QaN, String> questionCol = new TableColumn<>("Pytanie");
        questionCol.setCellValueFactory(new PropertyValueFactory<>("question"));
        questionCol.setCellFactory(TextFieldTableCell.forTableColumn());
        questionCol.setOnEditCommit(e -> {
            QaN qan = e.getRowValue();
            qan.setQuestion(e.getNewValue());
            updateFaqOnServer(qan);
        });

        TableColumn<QaN, String> answerCol = new TableColumn<>("Odpowiedź");
        answerCol.setCellValueFactory(new PropertyValueFactory<>("answer"));
        answerCol.setCellFactory(TextFieldTableCell.forTableColumn());
        answerCol.setOnEditCommit(e -> {
            QaN qan = e.getRowValue();
            qan.setAnswer(e.getNewValue());
            updateFaqOnServer(qan);
        });

        tableView.getColumns().addAll(idCol, questionCol, answerCol);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableView.setPrefHeight(400);

        //Usuwanie pytania

        Button deleteButton = new Button("Usuń zaznaczone pytanie");
        deleteButton.getStyleClass().add("button-delete");
        deleteButton.setOnAction(e -> {
            QaN selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                        "Czy na pewno chcesz usunąć to pytanie?",
                        ButtonType.YES, ButtonType.NO);
                confirm.showAndWait();

                if (confirm.getResult() == ButtonType.YES) {
                    deleteFaq(selected);
                }
            } else {
                showAlert(Alert.AlertType.WARNING, "Brak wyboru", "Zaznacz wpis do usunięcia.");
            }
        });

        Label infoLabel = new Label("Kliknij dwukrotnie w komórkę, aby edytować. Naciśnij Enter, aby zapisać.");
        infoLabel.getStyleClass().add("info-label");

        HBox addBox = createAddForm();

        vbox.getChildren().addAll(title, infoLabel, tableView, deleteButton, new Separator(), new Label("Dodaj nowe FAQ:"), addBox);

        loadData();

        return vbox;
    }

    /**
     * Wysyła zaktualizowany obiekt FAQ na serwer po edycji w tabeli.
     * W przypadku błędu przywraca poprzednie dane poprzez ponowne załadowanie listy.
     *
     * @param qan Obiekt {@link QaN} z nowymi danymi.
     */
    private void updateFaqOnServer(QaN qan) {
        Task<Boolean> task = controller.updateFaqTask(qan);
        task.setOnSucceeded(e -> {
            if (task.getValue()) {
                showAlert(Alert.AlertType.INFORMATION, "Sukces", "Pomyślnie zaktualizowano wpis FAQ.");
            } else {
                showAlert(Alert.AlertType.ERROR, "Błąd", "Nie udało się zapisać zmian (serwer odrzucił).");
                loadData();
            }
        });
        task.setOnFailed(e -> {
            showAlert(Alert.AlertType.ERROR, "Błąd", "Błąd połączenia z serwerem.");
            loadData();
        });
        new Thread(task).start();
    }

    /**
     * Inicjuje proces usuwania wpisu FAQ z bazy danych.
     *
     * @param qan Obiekt FAQ przeznaczony do usunięcia.
     */
    private void deleteFaq(QaN qan) {
        Task<Boolean> task = controller.deleteFaqTask(qan);
        task.setOnSucceeded(e -> {
            if (task.getValue()) {
                faqList.remove(qan);
                showAlert(Alert.AlertType.INFORMATION, "Sukces", "Usunięto wpis.");
            } else {
                showAlert(Alert.AlertType.ERROR, "Błąd", "Nie udało się usunąć wpisu.");
            }
        });
        task.setOnFailed(e -> {
            showAlert(Alert.AlertType.ERROR, "Błąd", "Błąd połączenia z serwerem.");
        });
        new Thread(task).start();
    }

    /**
     * Asynchronicznie ładuje wszystkie dane FAQ z serwera do tabeli.
     */
    private void loadData() {
        Task<List<QaN>> task = controller.getAllFaqTask();
        task.setOnSucceeded(e -> {
            if (task.getValue() != null) {
                faqList.setAll(task.getValue());
            }
        });
        new Thread(task).start();
    }

    /**
     * Tworzy formularz dodawania nowego pytania i odpowiedzi.
     *
     * @return Kontener {@link HBox} z polami tekstowymi i przyciskiem dodawania.
     */
    private HBox createAddForm() {
        TextField qField = new TextField();
        qField.setPromptText("Treść pytania...");
        qField.setPrefWidth(300);

        TextField aField = new TextField();
        aField.setPromptText("Treść odpowiedzi...");
        aField.setPrefWidth(300);

        Button addBtn = new Button("Dodaj");
        addBtn.getStyleClass().add("button-success");

        addBtn.setOnAction(e -> {
            if(qField.getText().isEmpty() || aField.getText().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Błąd", "Wypełnij oba pola!");
                return;
            }

            QaN newFaq = new QaN(qField.getText(), aField.getText());
            addBtn.setDisable(true);

            Task<Boolean> task = controller.addFaqTask(newFaq);
            task.setOnSucceeded(ev -> {
                addBtn.setDisable(false);
                if(task.getValue()) {
                    loadData();
                    qField.clear();
                    aField.clear();
                    showAlert(Alert.AlertType.INFORMATION, "Sukces", "Dodano nowe FAQ.");
                } else {
                    showAlert(Alert.AlertType.ERROR, "Błąd", "Nie udało się dodać wpisu.");
                }
            });
            task.setOnFailed(ev -> {
                addBtn.setDisable(false);
                showAlert(Alert.AlertType.ERROR, "Błąd", "Błąd połączenia z serwerem.");
            });
            new Thread(task).start();
        });

        HBox box = new HBox(10, qField, aField, addBtn);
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