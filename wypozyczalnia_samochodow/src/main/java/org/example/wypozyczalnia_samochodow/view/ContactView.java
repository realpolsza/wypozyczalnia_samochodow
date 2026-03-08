package org.example.wypozyczalnia_samochodow.view;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import org.example.wypozyczalnia_samochodow.MainWindow;

/**
 * Widok informacyjny prezentujący dane kontaktowe wypożyczalni.
 * <p>
 * Klasa ta odpowiada za wyświetlenie prostego interfejsu użytkownika,
 * który zawiera numer telefonu, fax oraz adres e-mail firmy.
 * </p>
 */
public class ContactView {

    /** Referencja do głównego okna aplikacji. */
    private final MainWindow mainWindow;

    /**
     * Konstruktor widoku kontaktu.
     *
     * @param mainWindow Referencja do głównego okna aplikacji.
     */
    public ContactView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    /**
     * Buduje i zwraca graficzny interfejs sekcji kontaktowej.
     * <p>
     * Metoda tworzy nagłówek oraz tabelaryczne zestawienie danych kontaktowych.
     * </p>
     *
     * @return Obiekt {@link Parent} reprezentujący gotowy widok kontaktu.
     */
    public Parent getView() {
        VBox vbox = new VBox(50);
        vbox.setAlignment(Pos.CENTER);

        //Nagłówek
        Text header = new Text("KONTAKT");
        header.getStyleClass().add("welcome-header");

        //Układ siatki
        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(20);
        gridPane.setVgap(20);

        //Dodawanie wierszy z etykietami i wartościami
        gridPane.addRow(0, new Text("Telefon: "), new Text("111-222-333"));
        gridPane.addRow(1, new Text("FAX: "), new Text("039571892305"));
        gridPane.addRow(2, new Text("Email: "), new Text("kontakt@triples.carrental.pl"));

        vbox.getChildren().addAll(header, gridPane);

        return vbox;
    }
}