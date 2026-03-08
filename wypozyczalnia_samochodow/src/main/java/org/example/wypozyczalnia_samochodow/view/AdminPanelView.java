package org.example.wypozyczalnia_samochodow.view;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.geometry.Pos;
import org.example.wypozyczalnia_samochodow.MainWindow;

import java.sql.SQLException;

/**
 * Główny widok panelu administratora.
 * <p>
 * Klasa ta pełni rolę menu dla użytkowników z uprawnieniami administratora.
 * Pozwala na szybki dostęp do czterech głównych modułów:
 * <ul>
 * <li>Zarządzania użytkownikami,</li>
 * <li>Zarządzania flotą samochodów,</li>
 * <li>Zarządzania sekcją pytań i odpowiedzi (FAQ),</li>
 * <li>Monitorowania i obsługi wszystkich wypożyczeń w systemie.</li>
 * </ul>
 * </p>
 */
public class AdminPanelView {

    /** Główne okno aplikacji służące do przełączania widoków. */
    private MainWindow mainWindow;

    /**
     * Konstruktor widoku panelu administratora.
     *
     * @param mainWindow Referencja do głównego okna aplikacji, niezbędna do nawigacji.
     */
    public AdminPanelView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    /**
     * Tworzy i zwraca graficzny interfejs menu administratora.
     * <p>
     * Układ oparty jest na kontenerze {@link VBox}, zawierającym przyciski prowadzące
     * do konkretnych widoków. Każdy przycisk jest powiązany
     * z odpowiednią metodą w {@link MainWindow}.
     * </p>
     *
     * @return Obiekt {@link Parent} zawierający przyciski nawigacyjne panelu.
     */
    public Parent getView() {
        VBox vbox = new VBox();

        //Inicjalizacja komponentów
        Button users = new Button("Użytkownicy...");
        Button cars = new Button("Auta...");
        Button faq = new Button("Faq...");
        Button rentals = new Button("Wypożyczenia...");

        Text text = new Text("Panel administratora");
        text.getStyleClass().add("welcome-header");

        //Akcja przycisku users
        users.setOnAction(event -> {
            try {
                mainWindow.showAdminUsersView();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });

        //Akcja przycisku cars
        cars.setOnAction(event -> {
            try {
                mainWindow.showAdminCarsView();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });

        //Akcja przycisku rentals
        rentals.setOnAction(event -> {
            try {
                mainWindow.showAdminRentalsView();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });

        //Akcja przycisku faq
        faq.setOnAction(event -> {
            try {
                mainWindow.showAdminFaqView();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });

        vbox.getChildren().addAll(text, users, cars, rentals, faq);
        vbox.setSpacing(10);
        vbox.setAlignment(Pos.CENTER);

        return vbox;
    }
}