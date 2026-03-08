package org.example.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 * Klasa odpowiedzialna za obsługę pojedynczego połączenia z klientem w osobnym wątku.
 * <p>
 * Implementuje interfejs {@link Runnable}, co pozwala na jej uruchomienie w puli wątków.
 * Odpowiada za:
 * <ol>
 * <li>Otwarcie strumieni wejścia/wyjścia dla gniazda sieciowego.</li>
 * <li>Odczytanie obiektu żądania (Request) przesłanego przez klienta.</li>
 * <li>Przekazanie żądania do {@link RequestDispatcher} w celu jego przetworzenia.</li>
 * <li>Bezpieczne zamknięcie połączenia po zakończeniu obsługi.</li>
 * </ol>
 * </p>
 */
public class ClientHandler implements Runnable {
    /** Gniazdo sieciowe połączonego klienta. */
    private final Socket socket;

    /** Dispatcher służący do przekierowania żądania do odpowiedniego kontrolera. */
    private final RequestDispatcher dispatcher;

    /**
     * Tworzy nowy obiekt obsługi klienta.
     *
     * @param socket Aktywne gniazdo połączenia z klientem.
     */
    public ClientHandler(Socket socket) {
        this.socket = socket;
        this.dispatcher = new RequestDispatcher();
    }

    /**
     * Główna metoda wątku obsługująca cykl życia zapytania.
     * <p>
     * Otwiera strumienie obiektowe, odczytuje pojedyncze żądanie, deleguje je do dispatchera
     * i zamyka gniazdo. W przypadku błędu komunikacji, wypisuje ślad stosu (stack trace).
     * </p>
     */
    @Override
    public void run() {
        try (
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream())
        ) {
            Object request = in.readObject();

            dispatcher.dispatch(request, out);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}