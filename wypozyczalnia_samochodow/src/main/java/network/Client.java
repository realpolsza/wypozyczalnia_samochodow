package network;

import java.io.*;
import java.net.Socket;
import java.util.Properties;

/**
 * Klasa klienta sieciowego odpowiedzialna za komunikację z serwerem.
 * <p>
 * Klient nawiązuje połączenie TCP z serwerem dla każdego wysyłanego żądania (request),
 * przesyła obiekt żądania i oczekuje na obiekt odpowiedzi (response).
 * </p>
 * <p>
 * Konfiguracja połączenia (adres hosta i port) jest wczytywana
 * z pliku client.properties znajdującego się w katalogu resources .
 * </p>
 */
public class Client {

    /** Adres IP lub nazwa hosta. */
    private static final String HOST;

    /** Port, na którym nasłuchuje serwer. */
    private static final int PORT;

    /*
     * Statyczny blok inicjalizacyjny.
     * Uruchamia się raz przy załadowaniu klasy. Odpowiada za wczytanie ustawień
     * z pliku client.properties. Jeśli plik nie istnieje lub dane są błędne,
     * aplikacja zostanie przerwana rzuceniem wyjątku RuntimeException.
     */
    static {
        Properties properties = new Properties();
        try (InputStream input = Client.class.getClassLoader().getResourceAsStream("client.properties")) {

            if (input == null) {
                throw new RuntimeException("Nie znaleziono pliku 'client.properties' w resources!");
            }
            properties.load(input);

            String loadedHost = properties.getProperty("server.host");
            if (loadedHost == null || loadedHost.trim().isEmpty()) {
                throw new RuntimeException("Brak klucza server.host w pliku konfiguracyjnym!");
            }
            HOST = loadedHost;

            String loadedPort = properties.getProperty("server.port");
            if (loadedPort == null || loadedPort.trim().isEmpty()) {
                throw new RuntimeException("Brak klucza server.port w pliku konfiguracyjnym!");
            }

            try {
                PORT = Integer.parseInt(loadedPort);
            } catch (NumberFormatException e) {
                throw new RuntimeException("Server.port nie jest poprawną liczbą!");
            }

        } catch (IOException e) {
            throw new RuntimeException("Błąd podczas wczytywania konfiguracji klienta", e);
        }
    }

    /** Domyślny konstruktor klienta. */
    public Client() {
    }

    /**
     * Wysyła obiekt żądania do serwera i oczekuje na odpowiedź.
     * <p>
     * Metoda otwiera nowe gniazdo (Socket), wysyła obiekt, odbiera odpowiedź i zamyka połączenie.
     * W przypadku błędu połączenia (np. serwer wyłączony), wypisuje błąd na standardowe wyjście błędów
     * i zwraca null.
     * </p>
     *
     * @param request Obiekt żądania.
     * @return Obiekt odpowiedzi z serwera.
     */
    public Object sendRequest(Object request) throws IOException, ClassNotFoundException{
        try (Socket socket = new Socket(HOST, PORT);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.writeObject(request);
            out.flush();

            return in.readObject();

        }
    }
}