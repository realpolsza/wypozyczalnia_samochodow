package org.example.wypozyczalnia_samochodow.view;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import model.User;
import org.example.wypozyczalnia_samochodow.MainWindow;

import java.sql.SQLException;

/**
 * Widok profilu użytkownika (Konto).
 * <p>
 * Klasa odpowiada za wyświetlanie informacji o aktualnie zalogowanym użytkowniku,
 * umożliwia edycję danych profilowych oraz wylogowanie z systemu.
 * W przypadku braku aktywnej sesji, widok wyświetla zachętę do zalogowania.
 * </p>
 */
public class AccountView {

    /** Główne okno aplikacji, służące do nawigacji między widokami. */
    private final MainWindow mainWindow;

    /**
     * Konstruktor widoku konta.
     *
     * @param mainWindow Referencja do głównego okna aplikacji.
     */
    public AccountView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    /**
     * Tworzy i zwraca graficzny interfejs użytkownika dla sekcji profilu.
     * <p>
     * Metoda dynamicznie sprawdza status zalogowania:
     * <ul>
     * <li>Jeśli użytkownik jest niezalogowany: wyświetla przycisk logowania.</li>
     * <li>Jeśli użytkownik jest zalogowany: wyświetla jego dane, przycisk edycji oraz wylogowania.</li>
     * </ul>
     * </p>
     *
     * @return Obiekt {@link Parent} zawierający układ graficzny widoku.
     */
    public Parent getView() {
        VBox vbox = new VBox();
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(20);

        //Brak zalogowanego użytkownika
        if (mainWindow.getCurrentUser() == null) {
            Text text = new Text("Proszę się zalogować...");
            text.getStyleClass().add("welcome-header");

            Button zaloguj = new Button("Zaloguj się...");
            zaloguj.setOnAction(e -> mainWindow.showLoginView());

            vbox.getChildren().addAll(text, zaloguj);
            return vbox;
        }

        //Użytkownik jest zalogowany
        User user = mainWindow.getCurrentUser();
        String info = String.format("Imię: %s\nNazwisko: %s\nE-mail: %s\nStatus: %s",
                user.getImie(),
                user.getNazwisko(),
                user.getEmail(),
                user.getIsAdmin() ? "Administrator" : "Użytkownik"
        );

        Text daneUzytkownika = new Text(info);
        daneUzytkownika.setStyle("-fx-font-size: 16px; -fx-text-alignment: center;");

        Button wyloguj = new Button("Wyloguj...");
        Button edytuj = new Button("Edytuj informacje...");

        //Wylogowanie z systemu
        wyloguj.setOnAction(e -> {
            mainWindow.setCurrentUser(null);
            mainWindow.showWelcomePage();
            mainWindow.getPanelButton().setDisable(true);
            mainWindow.getPanelButton().setVisible(false);
        });

        //Przejście do edycji informacji
        edytuj.setOnAction(e -> {
            try {
                mainWindow.showUserEditView();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });

        HBox hbox = new HBox();
        hbox.getChildren().addAll(wyloguj, edytuj);
        hbox.setSpacing(20);
        hbox.setAlignment(Pos.CENTER);

        vbox.getChildren().addAll(daneUzytkownika, hbox);

        return vbox;
    }
}