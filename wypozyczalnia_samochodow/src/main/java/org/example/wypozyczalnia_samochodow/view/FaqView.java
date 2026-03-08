package org.example.wypozyczalnia_samochodow.view;

import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import model.QaN;
import org.example.wypozyczalnia_samochodow.MainWindow;
import org.example.wypozyczalnia_samochodow.controller.Controller;

import java.util.List;

/**
 * Widok sekcji FAQ (Najczęściej Zadawane Pytania).
 * <p>
 * Klasa odpowiada za prezentację par: pytanie - odpowiedź.
 * Główne cechy tego widoku to:
 * <ul>
 * <li>Asynchroniczne pobieranie danych FAQ z serwera,</li>
 * <li>Wyświetlanie wskaźnika postępu ({@link ProgressIndicator}) podczas ładowania,</li>
 * <li>Dynamiczne tworzenie komponentów tekstowych dla każdego pobranego wpisu,</li>
 * <li>Obsługa komunikatów o braku danych lub błędach połączenia sieciowego.</li>
 * </ul>
 * </p>
 */
public class FaqView {

    /** Główne okno aplikacji, w którym osadzony jest widok. */
    private final MainWindow mainWindow;

    /** Kontroler pośredniczący w komunikacji z bazą danych FAQ na serwerze. */
    private final Controller controller;

    /**
     * Konstruktor widoku FAQ.
     * Inicjalizuje kontroler wymagany do pobrania danych.
     *
     * @param mainWindow Referencja do głównego okna aplikacji.
     */
    public FaqView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.controller = new Controller();
    }

    /**
     * Tworzy i zwraca interfejs graficzny sekcji FAQ.
     *
     * @return Przewijalny kontener {@link Parent} z treścią FAQ.
     */
    public Parent getView() {

        VBox vbox = new VBox(10);
        vbox.setAlignment(Pos.CENTER);
        vbox.getStyleClass().add("padded-container");

        //Wskaźnik ładowania
        ProgressIndicator progress = new ProgressIndicator();
        progress.setMaxSize(40, 40);
        vbox.getChildren().add(progress);

        Task<List<QaN>> task = controller.getAllFaqTask();

        //Obsługa pomyślnego pobrania danych
        task.setOnSucceeded(e -> {
            vbox.getChildren().clear();
            List<QaN> faqList = task.getValue();

            if (faqList == null || faqList.isEmpty()) {
                Text noData = new Text("Brak pytań i odpowiedzi w bazie.");
                vbox.getChildren().add(noData);
            } else {
                for (QaN q : faqList) {
                    //Pytanie
                    Text questionText = new Text(q.getQuestion());
                    questionText.getStyleClass().add("question-text");

                    //Odpowiedź
                    Text answerText = new Text(q.getAnswer());
                    answerText.setTextAlignment(TextAlignment.CENTER);
                    answerText.setWrappingWidth(400);

                    vbox.getChildren().addAll(questionText, answerText, new Separator());
                }
            }
        });

        task.setOnFailed(e -> {
            vbox.getChildren().clear();
            Text errorText = new Text("Nie udało się pobrać danych z serwera.");
            errorText.getStyleClass().add("error-text");

            Text detailsText = new Text("Sprawdź połączenie z internetem.");
            vbox.getChildren().addAll(errorText, detailsText);

            task.getException().printStackTrace();
        });

        new Thread(task).start();

        ScrollPane scrollPane = new ScrollPane(vbox);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().add("transparent-scroll");

        return scrollPane;
    }
}