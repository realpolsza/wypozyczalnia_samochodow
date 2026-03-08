package org.example.wypozyczalnia_samochodow.controller;

import javafx.concurrent.Task;
import model.QaN;
import network.Client;
import request.*;
import java.util.Collections;
import java.util.List;

/**
 * Kontroler odpowiedzialny za obsługę sekcji FAQ (Najczęściej Zadawane Pytania).
 * <p>
 * Klasa ta umożliwia komunikację z serwerem w celu pobierania listy pytań,
 * a także dodawania, edytowania i usuwania wpisów.
 * </p>
 */
public class FaqController {

    /**
     * Domyślny konstruktor kontrolera FAQ.
     */
    public FaqController() {
    }

    /**
     * Pobiera pełną listę pytań i odpowiedzi z serwera.
     * <p>
     * W przypadku błędu lub braku danych zwraca pustą listę.
     * </p>
     * @return Zadanie {@link Task} zwracające listę obiektów {@link QaN}.
     */
    public Task<List<QaN>> getAllFaqTask() {
        return new Task<>() {
            @Override
            protected List<QaN> call() throws Exception {
                Client client = new Client();
                Object responseObj = client.sendRequest(new GetAllFaqRequest());

                if (responseObj instanceof GetAllFaqResponse response) {
                    if (response.isSuccess() && response.getFaqList() != null) {
                        return response.getFaqList();
                    }
                }
                else if (responseObj instanceof GetFAQResponse oldRes) {
                    return oldRes.getFaqList();
                }

                return Collections.emptyList();
            }
        };
    }

    /**
     * Dodaje nowe pytanie i odpowiedź do bazy danych.
     *
     * @param faq Obiekt {@link QaN} zawierający treść pytania i odpowiedzi.
     * @return {@link Task} zwracający true, jeśli operacja dodawania się powiodła.
     */
    public Task<Boolean> addFaqTask(QaN faq) {
        return new Task<>() {
            @Override protected Boolean call() throws Exception {
                Client client = new Client();
                Object res = client.sendRequest(new AddFaqRequest(faq));
                return res instanceof FaqResponse && ((FaqResponse) res).isSuccess();
            }
        };
    }

    /**
     * Aktualizuje treść istniejącego pytania lub odpowiedzi.
     *
     * @param faq Obiekt {@link QaN} z zaktualizowanymi danymi.
     * @return {@link Task} zwracający true, jeśli edycja się powiodła.
     */
    public Task<Boolean> updateFaqTask(QaN faq) {
        return new Task<>() {
            @Override protected Boolean call() throws Exception {
                Client client = new Client();
                Object res = client.sendRequest(new UpdateFaqRequest(faq));
                return res instanceof FaqResponse && ((FaqResponse) res).isSuccess();
            }
        };
    }

    /**
     * Usuwa wybrane pytanie z bazy danych.
     *
     * @param faq Obiekt {@link QaN} do usunięcia.
     * @return {@link Task} zwracający true, jeśli usuwanie się powiodło.
     */
    public Task<Boolean> deleteFaqTask(QaN faq) {
        return new Task<>() {
            @Override protected Boolean call() throws Exception {
                Client client = new Client();
                Object res = client.sendRequest(new DeleteFaqRequest(faq.getId()));
                return res instanceof FaqResponse && ((FaqResponse) res).isSuccess();
            }
        };
    }
}