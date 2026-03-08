package org.example.server;

/**
 * Punkt wejścia aplikacji serwerowej.
 * <p>
 * Tworzy instancję serwera na porcie 2000 i uruchamia go.
 * </p>
 */
public class ServerApp {
    public static void main(String[] args) {
        new Server(2000).start();
    }
}