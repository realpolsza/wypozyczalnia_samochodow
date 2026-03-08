package org.example.wypozyczalnia_samochodow;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Car;
import model.User;
import org.example.wypozyczalnia_samochodow.view.*;

import java.sql.SQLException;
import java.util.Objects;

/**
 * Główna klasa aplikacji JavaFX pełniąca rolę głównego okna i kontrolera nawigacji.
 * <p>
 * MainWindow zarządza przełączaniem widoków w centralnej części układu {@link BorderPane}
 * oraz przechowuje stan aktualnie zalogowanego użytkownika.
 * </p>
 */
public class MainWindow extends Application {

    /** Główny kontener układu aplikacji. */
    private BorderPane root;

    /** Obiekt przechowujący dane aktualnie zalogowanego użytkownika (sesja). */
    private User currentUser = null;

    /** Przycisk dostępu do panelu administratora, widoczny tylko dla uprawnionych. */
    private Button panel;

    //Pola przechowujące instancje widoków
    private CarFleetView carFleetView;
    private ReservationView reservationView;
    private AccountView accountView;
    private FaqView faqView;
    private ContactView contactView;
    private LoginView loginView;
    private RegistrationView registrationView;
    private CarBookingView carBookingView;
    private CarTileView carTileView;
    private WelcomePage welcomePage;
    private AdminPanelView adminPanelView;
    private AdminUsersView adminUsersView;
    private AdminCarsView adminCarsView;
    private UserEditView userEditView;
    private AdminRentalsView adminRentalsView;
    private AdminFaqView adminFaqView;

    /**
     * Inicjalizuje główny interfejs użytkownika, pasek nawigacyjny oraz ładuje style CSS.
     * * @param stage Główna scena aplikacji.
     */
    @Override
    public void start(Stage stage) throws Exception {
        root = new BorderPane();
        HBox topBar = new HBox(10);

        //Konfiguracja Logo i powrotu do strony głównej
        Button logo = new Button();
        try {
            Image img = new Image(Objects.requireNonNull(getClass().getResource("/logo/carrent.jpg")).toExternalForm());
            ImageView logoView = new ImageView(img);
            logoView.setFitWidth(200);
            logoView.setFitHeight(150);
            logoView.setPreserveRatio(true);
            logo.setGraphic(logoView);
        } catch (Exception e) {
            logo.setText("CAR RENT");
        }
        logo.getStyleClass().add("Logo");
        logo.setOnAction(e -> showWelcomePage());

        //Przyciski paska nawigacyjnego
        Button flota = new Button("Flota");
        Button rezerwacje = new Button("Rezerwacje");
        Button konto = new Button("Konto");
        Button faq = new Button("FAQ");
        Button kontakt = new Button("Kontakt");
        panel = new Button("AdminDashboard");

        kontakt.getStyleClass().add("kontakt");

        panel.setDisable(true);
        panel.setVisible(false);

        //Rejestracja zdarzeń menu
        flota.setOnAction(e -> {
            try { showCarFleetView(); } catch (SQLException ex) { throw new RuntimeException(ex); }
        });
        rezerwacje.setOnAction(e -> {
            try { showReservationView(); } catch (SQLException ex) { ex.printStackTrace(); }
        });
        konto.setOnAction(e -> showAccountView());
        faq.setOnAction(e -> showFaqView());
        kontakt.setOnAction(e -> showContactView());
        panel.setOnAction(e -> showAdminPanelView());

        topBar.getChildren().addAll(logo, flota, rezerwacje, konto, faq, kontakt, panel);
        topBar.getStyleClass().add("topBar");

        root.setTop(topBar);
        showWelcomePage();

        Scene scene = new Scene(root, 1280, 960);
        try {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/stylesheet.css")).toExternalForm());
        } catch (Exception e) {
            System.out.println("Brak pliku stylesheet.css");
        }

        root.getStyleClass().add("root");
        stage.setScene(scene);
        stage.setTitle("Wypozyczalnia Samochodow");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    /** @return Aktualnie zalogowany użytkownik. */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Ustawia aktualnego użytkownika i zarządza widocznością przycisku administracyjnego.
     * * @param user Obiekt użytkownika logującego się do systemu.
     */
    public void setCurrentUser(User user) {
        this.currentUser = user;
        if (currentUser != null && currentUser.getIsAdmin()) {
            panel.setDisable(false);
            panel.setVisible(true);
        } else {
            panel.setDisable(true);
            panel.setVisible(false);
        }
    }

    public WelcomePage getWelcomePage() {
        if (welcomePage == null) welcomePage = new WelcomePage(this);
        return welcomePage;
    }

    public CarFleetView getCarFleetView() {
        if (carFleetView == null) carFleetView = new CarFleetView(this);
        return carFleetView;
    }

    public ReservationView getReservationView() {
        if (reservationView == null) reservationView = new ReservationView(this);
        return reservationView;
    }

    public AccountView getAccountView() {
        if (accountView == null) accountView = new AccountView(this);
        return accountView;
    }

    public FaqView getFaqView() {
        if (faqView == null) faqView = new FaqView(this);
        return faqView;
    }

    public ContactView getContactView() {
        if (contactView == null) contactView = new ContactView(this);
        return contactView;
    }

    public LoginView getLoginView() {
        if (loginView == null) loginView = new LoginView(this);
        return loginView;
    }

    public RegistrationView getRegistrationView() {
        if (registrationView == null) registrationView = new RegistrationView(this);
        return registrationView;
    }

    public CarBookingView getCarBookingView() {
        if (carBookingView == null) carBookingView = new CarBookingView(this);
        return carBookingView;
    }

    public CarTileView getCarTileView() {
        if (carTileView == null) carTileView = new CarTileView(this);
        return carTileView;
    }

    public UserEditView getUserEditView() {
        if (userEditView == null) userEditView = new UserEditView(this);
        return userEditView;
    }

    public AdminPanelView getAdminPanelView() {
        if (adminPanelView == null) adminPanelView = new AdminPanelView(this);
        return adminPanelView;
    }

    public AdminUsersView getAdminUsersView() {
        if (adminUsersView == null) adminUsersView = new AdminUsersView();
        return adminUsersView;
    }

    public AdminCarsView getAdminCarsView() {
        if (adminCarsView == null) adminCarsView = new AdminCarsView();
        return adminCarsView;
    }

    public AdminRentalsView getAdminRentalsView() {
        if (adminRentalsView == null) adminRentalsView = new AdminRentalsView();
        return adminRentalsView;
    }

    public AdminFaqView getAdminFaqView() {
        if (adminFaqView == null) adminFaqView = new AdminFaqView();
        return adminFaqView;
    }

    public void showWelcomePage() {
        root.setCenter(getWelcomePage().getView());
    }

    public void showCarFleetView() throws SQLException {
        root.setCenter(getCarFleetView().getView());
    }

    public void showReservationView() throws SQLException {
        root.setCenter(getReservationView().getView());
    }

    public void showAccountView() {
        root.setCenter(getAccountView().getView());
    }

    public void showFaqView() {
        root.setCenter(getFaqView().getView());
    }

    public void showContactView() {
        root.setCenter(getContactView().getView());
    }

    public void showLoginView() {
        root.setCenter(getLoginView().getView());
    }

    public void showRegistrationView() {
        root.setCenter(getRegistrationView().getView());
    }

    public void showUserEditView() throws SQLException {
        root.setCenter(getUserEditView().getView());
    }

    /** Przełącza na widok rezerwacji konkretnego auta. */
    public void showCarBookingView(Car car) {
        root.setCenter(getCarBookingView().getView(car));
    }

    public void showAdminPanelView() {
        root.setCenter(getAdminPanelView().getView());
    }

    public void showAdminUsersView() throws SQLException {
        root.setCenter(getAdminUsersView().getView());
    }

    public void showAdminCarsView() throws SQLException {
        root.setCenter(getAdminCarsView().getView());
    }

    public void showAdminRentalsView() throws SQLException {
        root.setCenter(getAdminRentalsView().getView());
    }

    public void showAdminFaqView() throws SQLException {
        root.setCenter(getAdminFaqView().getView());
    }

    public Button getPanelButton() {
        return panel;
    }
}