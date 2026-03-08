package org.example.wypozyczalnia_samochodow.view;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import org.example.wypozyczalnia_samochodow.MainWindow;

import java.sql.SQLException;

/**
 * Widok strony powitalnej aplikacji.
 * <p>
 * Klasa stanowi główny punkt wejścia do interfejsu użytkownika po uruchomieniu aplikacji.
 * Odpowiada za wyświetlenie komunikatu powitalnego oraz udostępnienie podstawowych
 * ścieżek nawigacji:
 * <ul>
 * <li>Przeglądanie floty pojazdów (dostępne dla wszystkich),</li>
 * <li>Przejście do panelu logowania/rejestracji (dostępne tylko dla gości).</li>
 * </ul>
 * </p>
 */
public class WelcomePage {

    /** Referencja do głównego okna aplikacji, służąca do zarządzania nawigacją między widokami. */
    private final MainWindow mainWindow;

    /**
     * Konstruktor widoku strony powitalnej.
     *
     * @param mainWindow Instancja głównego okna aplikacji.
     */
    public WelcomePage(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    /**
     * Tworzy i zwraca graficzny interfejs strony powitalnej.
     *
     * @return Kontener {@link Parent} zawierający elementy strony powitalnej.
     */
    public Parent getView() {

        //Nagłówek
        Text header = new Text("Witamy w wypożyczalni samochodowej TripleS");
        header.getStyleClass().add("welcome-header");

        //Przyciski
        Button logowanie = new Button("Zaloguj się / Załóż konto");
        Button flotaPojazdow = new Button("Przegladaj flote pojazdów");

        //Akcja przejścia do floty
        flotaPojazdow.setOnAction(e -> {
            try {
                mainWindow.showCarFleetView();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });

        if(mainWindow.getCurrentUser() != null) {
            //Użytkownik jest zalogowany - logowanie nie jest potrzebne
            logowanie.setDisable(true);
        } else {
            //Użytkownik jest gościem - przypisanie akcji przejścia do logowania
            logowanie.setOnAction(e -> {
                mainWindow.showLoginView();
            });
        }

        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(header, flotaPojazdow, logowanie);

        return vbox;
    }
}