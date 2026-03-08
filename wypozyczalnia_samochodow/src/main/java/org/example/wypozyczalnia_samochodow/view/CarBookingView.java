package org.example.wypozyczalnia_samochodow.view;

import javafx.beans.value.ChangeListener;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Callback;
import model.Car;
import model.User;
import org.example.wypozyczalnia_samochodow.MainWindow;
import org.example.wypozyczalnia_samochodow.controller.Controller;

import java.sql.SQLException;
import java.time.LocalDate;

/**
 * Widok szczegółowy samochodu wraz z formularzem rezerwacji.
 * <p>
 * Klasa odpowiada za:
 * <ul>
 * <li>Wyświetlanie pełnych danych technicznych pojazdu oraz jego opisu,</li>
 * <li>Asynchroniczne pobieranie i wyświetlanie zdjęcia samochodu z serwera,</li>
 * <li>Udostępnienie kalendarza do wyboru dat wypożyczenia,</li>
 * <li>Automatyczne wyliczanie całkowitego kosztu wynajmu,</li>
 * <li>Obsługę procesu rezerwacji z walidacją dostępności i statusu zalogowania.</li>
 * </ul>
 * </p>
 */
public class CarBookingView {

    /** Główne okno aplikacji do nawigacji i pobierania danych sesji. */
    private final MainWindow mainWindow;

    /** Kontroler pośredniczący w komunikacji z serwerem. */
    private final Controller controller;

    /** Zmienna przechowująca ostateczny koszt wypożyczenia wyliczony na podstawie dni. */
    private int kosztEnd;

    /**
     * Konstruktor widoku rezerwacji.
     *
     * @param mainWindow Referencja do głównego okna aplikacji.
     */
    public CarBookingView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.controller = new Controller();
    }

    /**
     * Buduje i zwraca interfejs graficzny szczegółów samochodu i formularza rezerwacji.
     * <p>
     * Metoda konfiguruje mechanizm kalendarzy, który uniemożliwia wybór
     * dat przeszłych oraz daty końcowej wcześniejszej niż początkowa. Zawiera również
     * nasłuchiwacze zmian, które na bieżąco aktualizują cenę całkowitą.
     * </p>
     *
     * @param car Obiekt {@link Car}, którego szczegóły są wyświetlane.
     * @return Kontener {@link Parent} zawierający kompletny widok rezerwacji.
     */
    public Parent getView(Car car) {
        User currentUser = mainWindow.getCurrentUser();

        // --- POPRAWKA TŁA ---
        VBox mainLayout = new VBox(20);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setPadding(new Insets(20));
        // Dodanie klasy stylu, która w Twoim CSS powinna odpowiadać za szare tło/padding
        mainLayout.getStyleClass().add("padded-container");

        Button zarezerwuj = new Button("Zarezerwuj teraz!");
        zarezerwuj.getStyleClass().add("button-success");

        Button back = new Button("Powrót");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(300);
        imageView.setFitHeight(200);
        imageView.setPreserveRatio(true);

        // Ładowanie zdjęcia
        try {
            java.net.URL placeholderUrl = getClass().getResource("/photos/unknown.jpg");
            if (placeholderUrl != null) {
                imageView.setImage(new Image(placeholderUrl.toExternalForm()));
            }
        } catch (Exception e) {}

        if (car.getImagePath() != null && !car.getImagePath().isEmpty()) {
            Task<Image> imageTask = controller.getCarImageTask(car.getImagePath());
            imageTask.setOnSucceeded(e -> {
                Image downloadedImage = imageTask.getValue();
                if (downloadedImage != null) imageView.setImage(downloadedImage);
            });
            new Thread(imageTask).start();
        }

        // Szczegóły pojazdu
        VBox carDetails = new VBox(10);
        carDetails.setAlignment(Pos.CENTER);

        Text header = new Text("Szczegóły i Rezerwacja: " + car.getBrand() + " " + car.getModel());
        header.getStyleClass().add("header-large");

        Text brand = new Text("Marka: " + car.getBrand());
        Text model = new Text("Model: " + car.getModel());
        Text year = new Text("Rocznik: " + car.getYear());
        Text engine = new Text("Silnik: " + car.getEngine());
        Text fuel = new Text("Paliwo: " + car.getFuel());
        Text cena = new Text("Cena: " + car.getPrice() + " PLN/doba");
        Text description = new Text(car.getDescription());

        // Konfiguracja kalendarzy
        GridPane datePane = new GridPane();
        datePane.setHgap(10);
        datePane.setVgap(10);

        Label datePickerLabel = new Label("Data od: ");
        DatePicker datePicker = new DatePicker(LocalDate.now());
        datePicker.setEditable(false);

        Label datePickerLabel2 = new Label("Data do: ");
        DatePicker datePicker2 = new DatePicker(LocalDate.now().plusDays(1));
        datePicker2.setEditable(false);

        // Blokada dat przeszłych dla daty początkowej
        datePicker.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                setDisable(empty || date.isBefore(LocalDate.now()));
            }
        });


        final Callback<DatePicker, DateCell> dayCellFactory2 = picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                LocalDate startDate = datePicker.getValue();

                setDisable(empty || date.isBefore(startDate == null ? LocalDate.now().plusDays(1) : startDate.plusDays(1)));
            }
        };
        datePicker2.setDayCellFactory(dayCellFactory2);


        // Listener, który pilnuje, aby zmiana daty początkowej przesuwała datę końcową
        datePicker.valueProperty().addListener((observable, oldVal, newVal) -> {
            if (newVal != null) {

                if (datePicker2.getValue() == null || datePicker2.getValue().isBefore(newVal.plusDays(1))) {
                    datePicker2.setValue(newVal.plusDays(1));
                }

                datePicker2.setDayCellFactory(dayCellFactory2);
            }
        });

        //Wyliczenie kosztu wypożyczenia
        final int[] days = {0};
        Text koszt = new Text("Koszt: ");
        koszt.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        ChangeListener<Object> costListener = (obs, oldVal, newVal) -> {
            if (datePicker.getValue() != null && datePicker2.getValue() != null) {
                long date1 = datePicker.getValue().toEpochDay();
                long date2 = datePicker2.getValue().toEpochDay();
                days[0] = (int) Math.abs(date1 - date2);

                kosztEnd = (days[0] != 0 ? days[0] : 1) * car.getPrice();
                koszt.setText("Koszt: " + kosztEnd + " PLN");
            }
        };

        datePicker.valueProperty().addListener(costListener);
        datePicker2.valueProperty().addListener(costListener);
        //Wymuszenie pierwszego przeliczenia
        costListener.changed(null, null, null);

        datePane.add(datePickerLabel, 0, 0);
        datePane.add(datePicker, 0, 1);
        datePane.add(datePickerLabel2, 1, 0);
        datePane.add(datePicker2, 1, 1);
        datePane.setAlignment(Pos.CENTER);

        carDetails.getChildren().addAll(brand, model, year, engine, fuel, new Separator(), description, datePane, koszt);

        //Akcja przycisku rezerwacji
        zarezerwuj.setOnAction(e -> {
            if (currentUser == null) {
                showAlert(Alert.AlertType.WARNING, "Wymagane logowanie", "Musisz się zalogować, aby zarezerwować auto.");
                mainWindow.showLoginView();
                return;
            }
            if (days[0] <= 0) {
                showAlert(Alert.AlertType.WARNING, "Nieprawidłowy okres", "Minimalny okres wypożyczenia to 1 dzień.");
                return;
            }

            zarezerwuj.setDisable(true);
            Task<Boolean> rentTask = controller.rentCarTask(currentUser, car, datePicker.getValue(), datePicker2.getValue(), kosztEnd);

            rentTask.setOnSucceeded(ev -> {
                zarezerwuj.setDisable(false);
                if (rentTask.getValue()) {
                    showAlert(Alert.AlertType.INFORMATION, "Sukces", "Zarezerwowano: " + car.getBrand() + " " + car.getModel());
                    mainWindow.showWelcomePage();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Błąd rezerwacji", "Auto niedostępne w tym terminie.");
                }
            });
            new Thread(rentTask).start();
        });

        back.setOnAction(e -> {
            try { mainWindow.showCarFleetView(); } catch (SQLException ex) { throw new RuntimeException(ex); }
        });

        HBox hbox = new HBox(10, zarezerwuj, back);
        hbox.setAlignment(Pos.CENTER);
        mainLayout.getChildren().addAll(header, imageView, carDetails, hbox);

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);


        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.getStyleClass().add("transparent-scroll");

        return scrollPane;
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