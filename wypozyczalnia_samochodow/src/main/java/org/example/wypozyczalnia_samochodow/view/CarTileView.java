package org.example.wypozyczalnia_samochodow.view;

import javafx.animation.FadeTransition;
import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Duration;
import model.Car;
import org.example.wypozyczalnia_samochodow.MainWindow;
import org.example.wypozyczalnia_samochodow.controller.Controller;

/**
 * Klasa odpowiedzialna za tworzenie pojedynczego kafelka prezentującego samochód.
 * <p>
 * Każdy kafelek zawiera zdjęcie pojazdu, podstawowe dane (marka, model, rocznik, paliwo, cena)
 * oraz przycisk prowadzący do szczegółów rezerwacji. Widok ten implementuje asynchroniczne
 * doczytywanie zdjęć z serwera.
 * </p>
 */
public class CarTileView {

    /** Referencja do głównego okna aplikacji dla celów nawigacji. */
    private final MainWindow mainWindow;

    /** Kontroler używany do pobierania zasobów z serwera. */
    private final Controller controller;

    /** Stała określająca szerokość zdjęcia w kafelku. */
    private static final int IMG_WIDTH = 300;

    /** Stała określająca wysokość zdjęcia w kafelku. */
    private static final int IMG_HEIGHT = 200;

    /**
     * Konstruktor widoku kafelka samochodu.
     *
     * @param mainWindow Instancja głównego okna aplikacji.
     */
    public CarTileView(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.controller = new Controller();
    }

    /**
     * Buduje i zwraca graficzny komponent reprezentujący pojedynczy samochód.
     * <p>
     * Metoda ta:
     * <ul>
     * <li>Inicjalizuje kontener wizualny kafelka,</li>
     * <li>Ustawia obraz zastępczy (placeholder) na czas ładowania właściwego zdjęcia,</li>
     * <li>Uruchamia zadanie pobierania zdjęcia z serwera w tle,</li>
     * </ul>
     * </p>
     *
     * @param car Obiekt modelu {@link Car} zawierający dane do wyświetlenia.
     * @return Kontener {@link VBox} stanowiący gotowy element interfejsu.
     */
    public VBox getView(Car car) {
        VBox carTile = new VBox(10);
        carTile.setAlignment(Pos.CENTER);

        carTile.setPrefWidth(IMG_WIDTH + 20);
        carTile.getStyleClass().add("car-tile");

        StackPane imageContainer = new StackPane();
        imageContainer.setPrefSize(IMG_WIDTH, IMG_HEIGHT);
        imageContainer.setMinSize(IMG_WIDTH, IMG_HEIGHT);
        imageContainer.setMaxSize(IMG_WIDTH, IMG_HEIGHT);
        imageContainer.getStyleClass().add("image-container");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(IMG_WIDTH);
        imageView.setFitHeight(IMG_HEIGHT);
        imageView.setPreserveRatio(true);

        imageContainer.getChildren().add(imageView);

        //Ustawienie domyślnego zdjęcia (placeholder)
        try {
            java.net.URL placeholderUrl = getClass().getResource("/photos/unknown.jpg");
            if (placeholderUrl != null) {
                imageView.setImage(new Image(placeholderUrl.toExternalForm()));
            }
        } catch (Exception e) {
        }

        //Ładowanie zdjęcia z serwera
        String serverPath = car.getImagePath();
        if (serverPath != null && !serverPath.trim().isEmpty()) {

            Task<Image> imageTask = controller.getCarImageTask(serverPath);

            imageTask.setOnSucceeded(e -> {
                Image downloadedImage = imageTask.getValue();
                if (downloadedImage != null) {
                    imageView.setOpacity(0);
                    imageView.setImage(downloadedImage);

                    StackPane.setAlignment(imageView, Pos.CENTER);

                    FadeTransition fade = new FadeTransition(Duration.millis(500), imageView);
                    fade.setFromValue(0.0);
                    fade.setToValue(1.0);
                    fade.play();
                }
            });

            new Thread(imageTask).start();
        }

        Text brand = new Text(car.getBrand().toUpperCase());
        brand.getStyleClass().add("tile-brand");

        Text model = new Text(car.getModel());
        model.getStyleClass().add("tile-model");

        Text details = new Text(car.getYear() + " • " + car.getFuel() + " • " + car.getPrice() + " PLN/doba");
        details.getStyleClass().add("tile-details");

        Button rezerwujButton = new Button("Szczegóły");
        rezerwujButton.setPrefWidth(IMG_WIDTH);
        rezerwujButton.getStyleClass().add("button-action");

        //Akcja przycisku rezerwuj
        rezerwujButton.setOnAction(e -> mainWindow.showCarBookingView(car));

        carTile.getChildren().addAll(
                imageContainer,
                brand,
                model,
                details,
                rezerwujButton
        );

        return carTile;
    }
}