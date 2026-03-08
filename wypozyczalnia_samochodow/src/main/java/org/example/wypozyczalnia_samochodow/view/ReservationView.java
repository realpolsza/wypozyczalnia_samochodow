package org.example.wypozyczalnia_samochodow.view;

import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import model.Rent;
import model.Car;
import org.example.wypozyczalnia_samochodow.MainWindow;
import org.example.wypozyczalnia_samochodow.controller.Controller;

import java.sql.SQLException;
import java.util.List;

/**
 * Widok wypożyczeń zalogowanego użytkownika.
 * <p>
 * Klasa odpowiada za prezentację listy wszystkich wypożyczeń przypisanych do aktualnej sesji klienta.
 * Główne funkcjonalności obejmują:
 * <ul>
 * <li>Weryfikację statusu zalogowania przed wyświetleniem danych,</li>
 * <li>Asynchroniczne pobieranie obiektów {@link Rent} (wraz z danymi o autach) z serwera,</li>
 * <li>Wyświetlanie zachęty do skorzystania z floty w przypadku braku wypożyczeń,</li>
 * <li>Możliwość szybkiego przejścia do logowania lub rejestracji dla gości.</li>
 * </ul>
 * </p>
 */
public class ReservationView {

    /** Referencja do głównego okna aplikacji do zarządzania sesją i nawigacją. */
    private final MainWindow mainWindow;

    /** Kontroler pośredniczący w komunikacji sieciowej. */
    private final Controller controller;

    /**
     * Konstruktor widoku rezerwacji.
     *
     * @param mainWindow Instancja głównego okna aplikacji.
     */
    public ReservationView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.controller = new Controller();
    }

    /**
     * Buduje i zwraca interfejs graficzny sekcji wypożyczeń.
     * <p>
     * Jeśli użytkownik jest zalogowany, metoda inicjuje zadanie w tle pobierające listę wypożyczeń.
     * W przeciwnym razie wyświetla panel zachęcający do autoryzacji.
     * Całość osadzona jest w {@link ScrollPane}, aby umożliwić przeglądanie długiej historii.
     * </p>
     *
     * @return Kontener {@link Parent} zawierający widok rezerwacji użytkownika.
     */
    public Parent getView() {
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));

        //Użytkownik zalogowany
        if (mainWindow.getCurrentUser() != null) {

            Text header = new Text(mainWindow.getCurrentUser().getImie() + " - twoje wypożyczenia!");
            header.getStyleClass().add("subheader");

            VBox contentBox = new VBox(10);
            contentBox.setAlignment(Pos.CENTER);

            ProgressIndicator progress = new ProgressIndicator();
            progress.setMaxSize(40, 40);

            contentBox.getChildren().add(progress);
            vbox.getChildren().addAll(header, contentBox);

            Task<List<Rent>> task = controller.getUserRentalsTask(mainWindow.getCurrentUser());

            task.setOnSucceeded(e -> {
                contentBox.getChildren().clear();
                List<Rent> rentals = task.getValue();

                if (rentals != null && !rentals.isEmpty()) {
                    StringBuilder sb = new StringBuilder();

                    for (Rent rent : rentals) {
                        Car car = rent.getCar();
                        //Formatowanie informacji o pojedynczym wypożyczeniu
                        sb.append("• ")
                                .append(car.getBrand()).append(" ").append(car.getModel())
                                .append("\n   Cena: ").append(rent.getTotalPrice()).append(" zł")
                                .append("\n   Okres: ").append(rent.getDateStart()).append(" - ").append(rent.getDateEnd())
                                .append("\n\n");
                    }

                    Text autaText = new Text(sb.toString());
                    autaText.setTextAlignment(TextAlignment.CENTER);
                    contentBox.getChildren().add(autaText);

                } else {
                    //Informacja o braku wypożyczeń
                    Text noRentsText = new Text("Tu pojawią się twoje wypożyczenia...\nWypożycz auto już teraz!");
                    noRentsText.setTextAlignment(TextAlignment.CENTER);
                    noRentsText.getStyleClass().add("info-text");

                    Button flotaButton = new Button("Przejdź do floty...");
                    flotaButton.getStyleClass().add("button-action");
                    flotaButton.setOnAction(ev -> {
                        try {
                            mainWindow.showCarFleetView();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    });

                    contentBox.getChildren().addAll(noRentsText, flotaButton);
                }
            });

            task.setOnFailed(e -> {
                contentBox.getChildren().clear();
                Text errorText = new Text("Nie udało się pobrać listy wypożyczeń.");
                contentBox.getChildren().add(errorText);
            });

            new Thread(task).start();

        }
        //Użytkownik niezalogowany
        else {
            Text logowanie = new Text("Musisz się zalogować, aby uzyskać dostęp do swoich wypożyczeń!");
            logowanie.setTextAlignment(TextAlignment.CENTER);
            logowanie.getStyleClass().add("welcome-header");

            HBox hbox = new HBox(10);
            hbox.setAlignment(Pos.CENTER);

            Button zaloguj = new Button("Zaloguj");
            Button zarejestruj = new Button("Zarejestruj");

            zaloguj.setOnAction(e -> mainWindow.showLoginView());
            zarejestruj.setOnAction(e -> mainWindow.showRegistrationView());

            hbox.getChildren().addAll(zaloguj, zarejestruj);
            vbox.getChildren().addAll(logowanie, hbox);
        }

        ScrollPane scrollPane = new ScrollPane(vbox);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().add("transparent-scroll");

        return scrollPane;
    }
}