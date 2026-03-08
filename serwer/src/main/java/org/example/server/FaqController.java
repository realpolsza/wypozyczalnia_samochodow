package org.example.server;

import request.*;
import service.FaqService;
import model.QaN;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;

/**
 * Kontroler serwerowy odpowiedzialny za obsługę żądań związanych z sekcją FAQ (Pytania i Odpowiedzi).
 * <p>
 * Pośredniczy między warstwą sieciową a logiką biznesową zawartą w {@link FaqService}.
 * Obsługuje operacje CRUD (Create, Read, Update, Delete) dla pytań.
 * </p>
 */
public class FaqController {

    /** Serwis realizujący operacje na bazie danych dla encji FAQ. */
    private final FaqService faqService = new FaqService();

    /**
     * Rozpoznaje typ żądania FAQ i przekierowuje do odpowiedniej metody obsługi.
     *
     * @param req Obiekt żądania.
     * @param out Strumień wyjściowy do klienta.
     * @throws IOException Błąd komunikacji sieciowej.
     */
    public void handle(Object req, ObjectOutputStream out) throws IOException {
        if (req instanceof GetAllFaqRequest) handleGetAllFaq(out);
        else if (req instanceof AddFaqRequest r) handleAddFaq(out, r);
        else if (req instanceof UpdateFaqRequest r) handleUpdateFaq(out, r);
        else if (req instanceof DeleteFaqRequest r) handleDeleteFaq(out, r);
        else if (req instanceof GetFAQRequest) handleGetFAQ(out);
    }

    /**
     * Pobiera pełną listę pytań dla panelu administratora.
     */
    private void handleGetAllFaq(ObjectOutputStream out) throws IOException {
        GetAllFaqResponse response;
        try {
            List<QaN> list = faqService.getAllFAQ();
            response = new GetAllFaqResponse(true, list);
        } catch (Exception e) {
            e.printStackTrace();
            response = new GetAllFaqResponse(false, null);
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Dodaje nowe pytanie do bazy danych.
     */
    private void handleAddFaq(ObjectOutputStream out, AddFaqRequest req) throws IOException {
        FaqResponse response;
        try {
            boolean success = faqService.addFAQ(req.getFaq());
            if (success) {
                response = new FaqResponse(true, "Pytanie zostało dodane.");
            } else {
                response = new FaqResponse(false, "Błąd bazy danych przy dodawaniu.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = new FaqResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Aktualizuje treść istniejącego pytania lub odpowiedzi.
     */
    private void handleUpdateFaq(ObjectOutputStream out, UpdateFaqRequest req) throws IOException {
        FaqResponse response;
        try {
            boolean success = faqService.updateFAQ(req.getFaq());
            if (success) {
                response = new FaqResponse(true, "Pytanie zaktualizowane.");
            } else {
                response = new FaqResponse(false, "Nie udało się zaktualizować (nie znaleziono ID).");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = new FaqResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Usuwa wybrane pytanie z bazy danych.
     */
    private void handleDeleteFaq(ObjectOutputStream out, DeleteFaqRequest req) throws IOException {
        FaqResponse response;
        try {
            boolean success = faqService.deleteFAQ(req.getId());
            if (success) {
                response = new FaqResponse(true, "Pytanie usunięte.");
            } else {
                response = new FaqResponse(false, "Nie udało się usunąć pytania.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = new FaqResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Pobiera listę pytań dla widoku klienta.
     */
    private void handleGetFAQ(ObjectOutputStream out) throws IOException {
        GetFAQResponse response;
        try {
            response = new GetFAQResponse(faqService.getAllFAQ());
        } catch (Exception e) {
            e.printStackTrace();
            response = new GetFAQResponse(List.of());
        }
        out.writeObject(response);
        out.flush();
    }
}