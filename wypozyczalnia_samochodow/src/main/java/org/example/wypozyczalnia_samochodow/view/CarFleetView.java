package org.example.wypozyczalnia_samochodow.view;

import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import model.Car;
import org.example.wypozyczalnia_samochodow.MainWindow;
import org.example.wypozyczalnia_samochodow.controller.Controller;

import java.sql.SQLException;
import java.util.List;

/**
 * Widok floty samochodów dostępnej dla klienta.
 * <p>
 * Klasa ta odpowiada za wyświetlanie galerii dostępnych pojazdów w układzie kafelkowym.
 * Główne funkcjonalności to:
 * <ul>
 * <li>Ładowanie listy dostępnych samochodów z serwera,</li>
 * <li>Wyszukiwanie pojazdów na podstawie frazy wpisanej przez użytkownika,</li>
 * <li>Obsługa wizualizacji ładowania danych za pomocą {@link ProgressIndicator}.</li>
 * </ul>
 * </p>
 */
public class CarFleetView {

    /** Główne okno aplikacji do nawigacji i dostępu do widoków kafelków. */
    private final MainWindow mainWindow;

    /** Kontener typu siatka, w którym umieszczane są kafelki pojazdów. */
    private TilePane carContainer;

    /** Kontroler pośredniczący w komunikacji sieciowej. */
    private Controller controller;

    /**
     * Konstruktor widoku floty.
     * Inicjalizuje kontroler oraz przypisuje referencję do głównego okna.
     *
     * @param mainWindow Referencja do głównego okna aplikacji.
     */
    public CarFleetView(MainWindow mainWindow) {
        this.controller = new Controller();
        this.mainWindow = mainWindow;
    }

    /**
     * Tworzy i zwraca graficzny interfejs przeglądarki floty.
     * <p>
     * Składa się z nagłówka, paska wyszukiwania oraz przewijalnego obszaru z kafelkami aut.
     * </p>
     *
     * @return Obiekt {@link Parent} reprezentujący kompletny widok floty.
     */
    public Parent getView() throws SQLException {

        VBox mainLayout = new VBox(10);
        mainLayout.setAlignment(Pos.TOP_CENTER);

        Text header = new Text("Flota pojazdów naszej wypożyczalni");
        header.getStyleClass().add("header-large");

        carContainer = new TilePane();
        carContainer.setHgap(20);
        carContainer.setVgap(20);
        carContainer.setAlignment(Pos.CENTER);

        //Konfiguracja paska wyszukiwania
        TextField searchBar = new TextField();
        searchBar.setPromptText("Wyszukiwarka pojazdów...");

        Button szukaj = new Button("Szukaj");

        HBox hbox3 = new HBox();
        hbox3.setSpacing(20);
        hbox3.setAlignment(Pos.CENTER);
        hbox3.getChildren().addAll(searchBar, szukaj);

        //Wskaźnik ładowania danych
        ProgressIndicator progress = new ProgressIndicator();
        progress.setVisible(false);
        progress.setMaxSize(50, 50);

        //Pobranie wszystkich aut
        loadCars("", carContainer, progress);

        //Akcja przycisku szukaj
        szukaj.setOnAction(event -> {
            loadCars(searchBar.getText().trim(), carContainer, progress);
        });

        mainLayout.getChildren().addAll(header, hbox3, progress, carContainer);

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().add("transparent-scroll");

        return scrollPane;
    }

    /**
     * Asynchronicznie pobiera dane o samochodach z serwera i aktualizuje interfejs.
     * <p>
     * Metoda decyduje, czy pobrać wszystkie dostępne auta, czy wykonać wyszukiwanie
     * na podstawie przekazanego zapytania (query).
     * </p>
     *
     * @param query Fraza wyszukiwania (jeśli pusta, pobiera wszystkie dostępne auta).
     * @param container Kontener, do którego zostaną dodane wygenerowane kafelki.
     * @param progress Wskaźnik postępu do pokazania/ukrycia w trakcie operacji.
     */
    private void loadCars(String query, TilePane container, ProgressIndicator progress) {
        progress.setVisible(true);
        container.getChildren().clear();

        Task<List<Car>> task;

        //Wybór w zależności od zapytania
        if (query == null || query.isEmpty()) {
            task = controller.getAvailableCarsTask();
        } else {
            task = controller.searchCarsTask(query);
        }

        //Obsługa sukcesu
        task.setOnSucceeded(e -> {
            progress.setVisible(false);
            List<Car> cars = task.getValue();

            if (cars == null || cars.isEmpty()) {
                Text text = new Text("Brak aut spełniających kryteria.");
                text.getStyleClass().add("info-text");
                container.getChildren().add(text);
            } else {
                container.setPrefColumns(3);
                carContainer.setMaxWidth(javafx.scene.layout.Region.USE_PREF_SIZE);
                for (Car car : cars) {
                    container.getChildren().add(
                            mainWindow.getCarTileView().getView(car)
                    );
                }
            }
        });

        task.setOnFailed(e -> {
            progress.setVisible(false);
            Text err = new Text("Błąd połączenia z serwerem.");
            err.getStyleClass().add("error-text");
            container.getChildren().add(err);
        });

        new Thread(task).start();
    }
}