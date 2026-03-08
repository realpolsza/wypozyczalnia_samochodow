package org.example.wypozyczalnia_samochodow.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.util.converter.IntegerStringConverter;
import model.Car;
import org.controlsfx.control.textfield.CustomTextField;
import org.example.wypozyczalnia_samochodow.controller.Controller;

import java.io.File;
import java.util.List;

/**
 * Widok panelu administracyjnego do zarządzania flotą samochodów.
 * <p>
 * Klasa ta umożliwia administratorowi pełną kontrolę nad bazą pojazdów, w tym:
 * <ul>
 * <li>Wyświetlanie wszystkich samochodów w interaktywnej tabeli,</li>
 * <li>Edycję danych pojazdów bezpośrednio w komórkach tabeli,</li>
 * <li>Usuwanie wybranych samochodów z systemu,</li>
 * <li>Dodawanie nowych samochodów wraz z przesyłaniem zdjęcia na serwer.</li>
 * </ul>
 * Wszystkie operacje zapisu i odczytu są wykonywane asynchronicznie, aby zapewnić
 * płynność działania interfejsu.
 * </p>
 */
public class AdminCarsView {

    /** Centralny kontroler aplikacji do obsługi logiki biznesowej i sieciowej. */
    private final Controller controller;

    /**
     * Konstruktor widoku administracyjnego aut.
     * Inicjalizuje kontroler wymagany do komunikacji z serwerem.
     */
    public AdminCarsView() {
        this.controller = new Controller();
    }

    /**
     * Buduje i zwraca główny układ graficzny panelu zarządzania autami.
     * <p>
     * Metoda tworzy i konfiguruje tabelę {@link TableView}, definiuje kolumny z możliwością edycji
     * oraz przygotowuje przyciski akcji i formularz dodawania pojazdów.
     * </p>
     *
     * @return Obiekt {@link Parent} zawierający kompletny interfejs panelu administratora.
     */
    public Parent getView() {
        VBox mainLayout = new VBox(20);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.getStyleClass().add("padded-container");

        TableView<Car> tableView = new TableView<>();
        tableView.setEditable(true);

        ObservableList<Car> cars = FXCollections.observableArrayList();
        tableView.setItems(cars);

        //Konfiguracja kolumn

        TableColumn<Car, Integer> carIDCol = new TableColumn<>("ID");
        carIDCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Car, String> carBrandCol = new TableColumn<>("Marka");
        carBrandCol.setCellValueFactory(new PropertyValueFactory<>("brand"));
        carBrandCol.setCellFactory(TextFieldTableCell.forTableColumn());
        carBrandCol.setOnEditCommit(e -> {
            Car car = e.getRowValue();
            car.setBrand(e.getNewValue());
            updateCarOnServer(car, cars);
        });

        TableColumn<Car, String> carModelCol = new TableColumn<>("Model");
        carModelCol.setCellValueFactory(new PropertyValueFactory<>("model"));
        carModelCol.setCellFactory(TextFieldTableCell.forTableColumn());
        carModelCol.setOnEditCommit(e -> {
            Car car = e.getRowValue();
            car.setModel(e.getNewValue());
            updateCarOnServer(car, cars);
        });

        TableColumn<Car, Integer> carYearCol = new TableColumn<>("Rok produkcji");
        carYearCol.setCellValueFactory(new PropertyValueFactory<>("year"));
        carYearCol.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        carYearCol.setOnEditCommit(e -> {
            if (e.getNewValue() != null) {
                Car car = e.getRowValue();
                car.setYear(e.getNewValue());
                updateCarOnServer(car, cars);
            } else {
                showAlert(Alert.AlertType.WARNING, "Błąd danych", "Rok produkcji nie może być pusty!");
                loadCarsData(cars);
            }
        });

        TableColumn<Car, String> carEngineCol = new TableColumn<>("Silnik");
        carEngineCol.setCellValueFactory(new PropertyValueFactory<>("engine"));
        carEngineCol.setCellFactory(TextFieldTableCell.forTableColumn());
        carEngineCol.setOnEditCommit(e -> {
            Car car = e.getRowValue();
            car.setEngine(e.getNewValue());
            updateCarOnServer(car, cars);
        });

        TableColumn<Car, String> carFuelCol = new TableColumn<>("Paliwo");
        carFuelCol.setCellValueFactory(new PropertyValueFactory<>("fuel"));
        carFuelCol.setCellFactory(TextFieldTableCell.forTableColumn());
        carFuelCol.setOnEditCommit(e -> {
            Car car = e.getRowValue();
            car.setFuel(e.getNewValue());
            updateCarOnServer(car, cars);
        });

        TableColumn<Car, String> carImageCol = new TableColumn<>("Nazwa pliku");
        carImageCol.setCellValueFactory(new PropertyValueFactory<>("imagePath"));
        carImageCol.setCellFactory(TextFieldTableCell.forTableColumn());
        carImageCol.setOnEditCommit(e -> {
            Car car = e.getRowValue();
            car.setImagePath(e.getNewValue());
            updateCarOnServer(car, cars);
        });

        TableColumn<Car, Integer> carPriceCol = new TableColumn<>("Cena/dobe");
        carPriceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        carPriceCol.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        carPriceCol.setOnEditCommit(e -> {
            if (e.getNewValue() != null) {
                Car car = e.getRowValue();
                car.setPrice(e.getNewValue());
                updateCarOnServer(car, cars);
            } else {
                showAlert(Alert.AlertType.WARNING, "Błąd danych", "Cena nie może być pusta!");
                loadCarsData(cars);
            }
        });

        TableColumn<Car, String> carDescriptionCol = new TableColumn<>("Opis");
        carDescriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        carDescriptionCol.setCellFactory(TextFieldTableCell.forTableColumn());
        carDescriptionCol.setPrefWidth(200);
        carDescriptionCol.setOnEditCommit(e -> {
            Car car = e.getRowValue();
            car.setDescription(e.getNewValue());
            updateCarOnServer(car, cars);
        });

        tableView.getColumns().addAll(carIDCol, carBrandCol, carModelCol, carYearCol, carEngineCol, carFuelCol, carPriceCol, carDescriptionCol, carImageCol);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableView.setPrefHeight(300);

        loadCarsData(cars);

        //Obsługa usuwania auta

        Button deleteButton = new Button("Usuń zaznaczone auto");
        deleteButton.getStyleClass().add("button-delete");
        deleteButton.setOnAction(e -> {
            Car selectedCar = tableView.getSelectionModel().getSelectedItem();
            if (selectedCar == null) {
                showAlert(Alert.AlertType.WARNING, "Brak wyboru", "Zaznacz auto, które chcesz usunąć.");
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Czy na pewno usunąć auto: " + selectedCar.getBrand() + " " + selectedCar.getModel() + "?", ButtonType.YES, ButtonType.NO);
            confirm.showAndWait();
            if (confirm.getResult() != ButtonType.YES) return;

            deleteButton.setDisable(true);
            Task<Boolean> task = controller.deleteCarTask(selectedCar);

            task.setOnSucceeded(ev -> {
                deleteButton.setDisable(false);
                if (task.getValue()) {
                    cars.remove(selectedCar);
                    showAlert(Alert.AlertType.INFORMATION, "Sukces", "Usunięto pojazd.");
                } else {
                    showAlert(Alert.AlertType.ERROR, "Błąd", "Nie udało się usunąć pojazdu.");
                }
            });

            task.setOnFailed(ev -> {
                deleteButton.setDisable(false);
                showAlert(Alert.AlertType.ERROR, "Błąd", "Błąd połączenia z serwerem.");
            });
            new Thread(task).start();
        });

        Label title = new Label("Zarządzanie Autami");
        title.getStyleClass().add("admin-title");

        Label infoLabel = new Label("Kliknij dwukrotnie w komórkę, aby edytować. Naciśnij Enter, aby zapisać.");
        infoLabel.getStyleClass().add("info-label");

        VBox addForm = createAddCarForm(cars);

        mainLayout.getChildren().addAll(
                title,
                infoLabel,
                tableView,
                deleteButton,
                new Separator(),
                new Label("Dodaj nowe auto:"),
                addForm
        );

        return mainLayout;
    }

    /**
     * Wysyła zaktualizowane dane samochodu na serwer.
     * <p>
     * Metoda wywoływana po zatwierdzeniu edycji w dowolnej komórce tabeli.
     * W przypadku niepowodzenia odświeża dane w tabeli, aby przywrócić stan zgodny z bazą.
     * </p>
     *
     * @param car Obiekt samochodu ze zmodyfikowanymi danymi.
     * @param carsListToReload Lista do ewentualnego przeładowania w razie błędu.
     */
    private void updateCarOnServer(Car car, ObservableList<Car> carsListToReload) {
        try {
            Task<Boolean> task = controller.updateCarTask(car);

            task.setOnSucceeded(e -> {
                if (!task.getValue()) {
                    showAlert(Alert.AlertType.ERROR, "Błąd", "Serwer nie zapisał zmian.");
                    loadCarsData(carsListToReload);
                } else {
                    showAlert(Alert.AlertType.INFORMATION, "Sukces", "Pomyślnie zaktualizowano dane pojazdu.");
                }
            });

            task.setOnFailed(e -> {
                showAlert(Alert.AlertType.ERROR, "Błąd", "Błąd połączenia z serwerem.");
                loadCarsData(carsListToReload);
            });

            new Thread(task).start();
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Błąd", "Wystąpił błąd: " + e.getMessage());
        }
    }

    /**
     * Tworzy formularz dodawania nowego samochodu.
     * <p>
     * Formularz zawiera pola tekstowe dla parametrów pojazdu oraz
     * wybieranie pliku zdjęcia z dysku.
     * </p>
     *
     * @param cars Referencja do listy samochodów, aby odświeżyć widok po dodaniu.
     * @return Kontener {@link VBox} z formularzem.
     */
    private VBox createAddCarForm(ObservableList<Car> cars) {
        GridPane formGrid = new GridPane();
        formGrid.setAlignment(Pos.CENTER);
        formGrid.setHgap(10);
        formGrid.setVgap(10);

        CustomTextField brand = new CustomTextField(); brand.setPromptText("Marka");
        CustomTextField model = new CustomTextField(); model.setPromptText("Model");
        CustomTextField year = new CustomTextField(); year.setPromptText("Rok");
        CustomTextField engine = new CustomTextField(); engine.setPromptText("Silnik");
        CustomTextField fuel = new CustomTextField(); fuel.setPromptText("Paliwo");
        CustomTextField price = new CustomTextField(); price.setPromptText("Cena (PLN)");
        CustomTextField description = new CustomTextField(); description.setPromptText("Opis");

        Label imageLabel = new Label("Zdjęcie: Brak");
        Button selectImageButton = new Button("Wybierz...");
        final File[] selectedImageFile = {null};

        selectImageButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Obrazy", "*.jpg", "*.png", "*.jpeg"));
            File file = fileChooser.showOpenDialog(null);
            if (file != null) {
                selectedImageFile[0] = file;
                imageLabel.setText(file.getName());
            }
        });

        Button saveCar = new Button("Dodaj auto");
        saveCar.getStyleClass().add("button-success");

        addRow(formGrid, "Marka:", brand, 0);
        addRow(formGrid, "Model:", model, 1);
        addRow(formGrid, "Rok:", year, 2);
        addRow(formGrid, "Silnik:", engine, 3);
        addRow(formGrid, "Paliwo:", fuel, 4);
        addRow(formGrid, "Cena:", price, 5);
        addRow(formGrid, "Opis:", description, 6);

        HBox imgBox = new HBox(10, selectImageButton, imageLabel);
        imgBox.setAlignment(Pos.CENTER_LEFT);
        formGrid.add(new Label("Zdjęcie:"), 0, 7);
        formGrid.add(imgBox, 1, 7);

        formGrid.add(saveCar, 1, 8);

        saveCar.setOnAction(e -> {
            if (isAnyEmpty(brand, model, year, engine, fuel, price, description)) {
                showAlert(Alert.AlertType.WARNING, "Błąd", "Wypełnij wszystkie pola!");
                return;
            }
            try {
                Car newCar = new Car(brand.getText(), model.getText(), Integer.parseInt(year.getText()),
                        engine.getText(), fuel.getText(), null, Integer.parseInt(price.getText()), description.getText());

                saveCar.setDisable(true);
                Task<Boolean> task = controller.addCarTask(newCar, selectedImageFile[0]);
                task.setOnSucceeded(ev -> {
                    saveCar.setDisable(false);
                    if (task.getValue()) {
                        showAlert(Alert.AlertType.INFORMATION, "Sukces", "Dodano auto.");
                        loadCarsData(cars);
                        brand.clear(); model.clear(); year.clear(); engine.clear();
                        fuel.clear(); price.clear(); description.clear();
                        selectedImageFile[0] = null; imageLabel.setText("Brak");
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Błąd", "Serwer odrzucił dodawanie.");
                    }
                });
                new Thread(task).start();
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Błąd", "Rok i Cena muszą być liczbami!");
            }
        });

        VBox box = new VBox(formGrid);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    /**
     * Pomocnicza metoda dodająca wiersz z etykietą i polem sterującym do formularza.
     */
    private void addRow(GridPane grid, String label, Control field, int row) {
        grid.add(new Label(label), 0, row);
        grid.add(field, 1, row);
    }

    /**
     * Asynchronicznie pobiera aktualną listę samochodów z serwera i aktualizuje widok tabeli.
     *
     * @param list Lista typu {@link ObservableList}, która zostanie zaktualizowana danymi z bazy.
     */
    private void loadCarsData(ObservableList<Car> list) {
        Task<List<Car>> task = controller.getAllCarsTask();
        task.setOnSucceeded(e -> {
            if (task.getValue() != null) list.setAll(task.getValue());
        });
        new Thread(task).start();
    }

    /**
     * Sprawdza, czy którekolwiek z przekazanych pól tekstowych jest puste lub zawiera same spacje.
     */
    private boolean isAnyEmpty(TextInputControl... fields) {
        for (TextInputControl f : fields) {
            if (f.getText() == null || f.getText().trim().isEmpty()) return true;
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