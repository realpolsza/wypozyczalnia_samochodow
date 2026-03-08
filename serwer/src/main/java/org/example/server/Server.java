package org.example.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Główna klasa serwera.
 * <p>
 * Odpowiada za:
 * <ul>
 * <li>Uruchomienie gniazda serwerowego (ServerSocket) na wskazanym porcie.</li>
 * <li>Nasłuchiwanie przychodzących połączeń w nieskończonej pętli.</li>
 * <li>Zarządzanie pulą wątków (ThreadPool) w celu równoległej obsługi wielu klientów.</li>
 * </ul>
 * </p>
 */
public class Server {
    /** Port, na którym nasłuchuje serwer. */
    private final int port;

    /** Pula wątków do obsługi klientów. Użycie puli zapobiega przeciążeniu systemu zbyt dużą liczbą wątków. */
    private final ExecutorService pool;

    /**
     * Konfiguruje serwer.
     *
     * @param port Numer portu.
     */
    public Server(int port) {
        this.port = port;
        //Pula 10 wątków oznacza, że maksymalnie 10 klientów może być obsługiwanych jednocześnie
        this.pool = Executors.newFixedThreadPool(10);
    }

    /**
     * Uruchamia serwer.
     * Metoda ta zawiera nieskończoną pętlę akceptującą połączenia.
     */
    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serwer uruchomiony na porcie " + port);

            while (true) {
                //Blokuje wątek do momentu nawiązania połączenia przez klienta
                Socket clientSocket = serverSocket.accept();

                //Zleca obsługę klienta do puli wątków (klasa ClientHandler)
                pool.execute(new ClientHandler(clientSocket));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}