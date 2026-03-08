package org.example.server;

import model.Car;
import request.*;
import service.CarService;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Kontroler serwerowy odpowiedzialny za obsługę żądań związanych z flotą samochodową.
 * <p>
 * Klasa ta pełni rolę dyspozytora. Odbiera obiekty żądań przesyłane przez sieć,
 * rozpoznaje ich typ (np. dodanie auta, pobranie listy, pobranie zdjęcia) i deleguje
 * wykonanie operacji do warstwy logiki biznesowej ({@link CarService}) lub wykonuje operacje
 * na systemie plików serwera (zapis/odczyt zdjęć).
 * </p>
 */
public class CarController {

    /** Serwis logiki biznesowej do operacji na bazie danych samochodów. */
    private final CarService carService = new CarService();

    /**
     * Główna metoda obsługująca przychodzące żądania.
     * <p>
     * Rozpoznaje typ obiektu `req` przy użyciu instrukcji `instanceof` i przekierowuje
     * go do odpowiedniej metody prywatnej obsługującej konkretną logikę.
     * </p>
     *
     * @param req Obiekt żądania odebrany od klienta (musi implementować Serializable).
     * @param out Strumień wyjściowy, na który zostanie wysłana odpowiedź (Response).
     * @throws IOException W przypadku błędów komunikacji sieciowej.
     */
    public void handle(Object req, ObjectOutputStream out) throws IOException {
        if (req instanceof GetAvailableCarsRequest) handleGetAvailableCars(out);
        else if (req instanceof AddCarRequest r) handleAddCar(out, r);
        else if (req instanceof DeleteCarRequest r) handleDeleteCar(out, r);
        else if (req instanceof FindCarsRequest r) handleFindCars(out, r);
        else if (req instanceof GetAllCarsRequest) handleGetAllCars(out);
        else if (req instanceof UpdateCarRequest r) handleUpdateCar(out, r);
        else if (req instanceof GetCarImageRequest r) handleGetCarImage(out, r);
    }

    /**
     * Obsługuje pobieranie listy samochodów dostępnych do wypożyczenia.
     *
     * @param out Strumień do wysłania odpowiedzi {@link GetAvailableCarsResponse}.
     * @throws IOException Błąd strumienia.
     */
    private void handleGetAvailableCars(ObjectOutputStream out) throws IOException {
        GetAvailableCarsResponse response;

        try {
            List<Car> cars = carService.getAllAvailableCars();
            response = new GetAvailableCarsResponse(true, "Poprawnie pobrano auta", cars);
        } catch (Exception e) {
            e.printStackTrace();

            response = new GetAvailableCarsResponse(
                    false,
                    "Serwer nie może połączyć się z bazą danych. Spróbuj później.",
                    List.of()
            );
        }

        out.writeObject(response);
        out.flush();
    }

    /**
     * Obsługuje dodawanie nowego samochodu wraz z zapisem zdjęcia na serwerze.
     * <p>
     * Metoda wykonuje następujące kroki:
     * <ol>
     * <li>Sprawdza, czy żądanie zawiera dane binarne zdjęcia.</li>
     * <li>Generuje unikalną nazwę pliku w katalogu `carimages/`.</li>
     * <li>Zapisuje plik na serwerze.</li>
     * <li>Aktualizuje ścieżkę do zdjęcia w obiekcie {@link Car}.</li>
     * <li>Zapisuje dane samochodu w bazie danych.</li>
     * </ol>
     * </p>
     *
     * @param out Strumień do wysłania odpowiedzi.
     * @param req Żądanie zawierające dane samochodu i opcjonalnie bajty obrazka.
     * @throws IOException Błąd zapisu pliku lub strumienia.
     */
    private void handleAddCar(ObjectOutputStream out, AddCarRequest req) throws IOException {
        AddCarResponse response;
        try {
            Car car = req.getCar();
            byte[] imageBytes = req.getImageBytes();

            if (imageBytes != null && req.getImageFileName() != null) {

                String originalName = req.getImageFileName();
                String extension = "";
                int i = originalName.lastIndexOf('.');
                if (i > 0) {
                    extension = originalName.substring(i);
                }

                //Generowanie unikalnej nazwy pliku na serwerze
                String serverFileName = "car_" + java.util.UUID.randomUUID().toString() + extension;
                String serverPhotosDir = "carimages/";

                //Utworzenie katalogu jeśli nie istnieje
                Files.createDirectories(Paths.get(serverPhotosDir));

                Path filePath = Paths.get(serverPhotosDir + serverFileName);
                Files.write(filePath, imageBytes);

                car.setImagePath(serverFileName);

            } else {
                car.setImagePath("unknown.jpg");
            }

            boolean dbSuccess = carService.saveCar(car);

            if (dbSuccess) {
                response = new AddCarResponse(true, "Dodano auto ze zdjęciem.");
            } else {
                response = new AddCarResponse(false, "Błąd bazy danych.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response = new AddCarResponse(false, "Błąd zapisu pliku");
        }

        out.writeObject(response);
        out.flush();
    }

    /**
     * Obsługuje usuwanie samochodu z bazy danych.
     *
     * @param out Strumień odpowiedzi.
     * @param deleteCarRequest Żądanie zawierające obiekt auta do usunięcia.
     * @throws IOException Błąd strumienia.
     */
    private void handleDeleteCar(ObjectOutputStream out, DeleteCarRequest deleteCarRequest) throws IOException {
        DeleteCarResponse response;

        try {
            carService.deleteCar(deleteCarRequest.getCar());
            response = new DeleteCarResponse(true, "Poprawnie usunieto auto z bazy");
        } catch (Exception e) {
            response = new DeleteCarResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }

        out.writeObject(response);
        out.flush();
    }

    /**
     * Obsługuje wyszukiwanie samochodów na podstawie frazy (marki lub modelu).
     *
     * @param out Strumień odpowiedzi.
     * @param findCarsRequest Żądanie zawierające frazę wyszukiwania ("like").
     * @throws IOException Błąd strumienia.
     */
    private void handleFindCars(ObjectOutputStream out, FindCarsRequest findCarsRequest) throws IOException {
        FindCarsResponse response;

        try {
            List<Car> cars = carService.findCars(findCarsRequest.getLike());
            response = new FindCarsResponse(
                    true,
                    "Poprawnie wyszukano auta",
                    cars
            );
        } catch (Exception e) {
            e.printStackTrace();

            response = new FindCarsResponse(
                    false,
                    "Serwer nie może połączyć się z bazą danych. Spróbuj później.",
                    List.of()
            );
        }

        out.writeObject(response);
        out.flush();
    }

    /**
     * Obsługuje żądanie pobrania pliku graficznego (zdjęcia) z serwera.
     * <p>
     * Odczytuje plik z katalogu `carimages/` na podstawie nazwy przekazanej w żądaniu
     * i przesyła go jako tablicę bajtów do klienta.
     * </p>
     *
     * @param out Strumień odpowiedzi.
     * @param req Żądanie zawierające nazwę pliku.
     * @throws IOException Błąd odczytu pliku lub strumienia.
     */
    private void handleGetCarImage(ObjectOutputStream out, GetCarImageRequest req) throws IOException {
        GetCarImageResponse response;
        try {
            String folderPath = "carimages/";
            String fileName = req.getImageName();

            if (fileName == null || fileName.isEmpty()) {
                fileName = "unknown.jpg";
            }

            //Zabezpieczenie przed wychodzeniem poza katalog
            if (fileName.startsWith("/")) {
                fileName = fileName.substring(1);
            }

            Path path = Paths.get(folderPath + fileName);

            if (Files.exists(path)) {
                byte[] bytes = Files.readAllBytes(path);
                response = new GetCarImageResponse(true, bytes, "Pobrano zdjęcie");
            } else {
                System.out.println("Nie znaleziono pliku: " + path.toAbsolutePath());
                response = new GetCarImageResponse(false, null, "Nie znaleziono zdjęcia na serwerze");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = new GetCarImageResponse(false, null, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }

        out.writeObject(response);
        out.flush();
    }

    /**
     * Obsługuje pobranie pełnej listy wszystkich samochodów.
     *
     * @param out Strumień odpowiedzi.
     * @throws IOException Błąd strumienia.
     */
    private void handleGetAllCars(ObjectOutputStream out) throws IOException {
        GetAllCarsResponse response;
        try {
            List<Car> cars = carService.getAllCars();
            response = new GetAllCarsResponse(true, "Pobrano pełną listę aut", cars);
        } catch (Exception e) {
            e.printStackTrace();
            response = new GetAllCarsResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.", null);
        }
        out.writeObject(response);
        out.flush();
    }

    /**
     * Obsługuje aktualizację danych istniejącego samochodu.
     *
     * @param out Strumień odpowiedzi.
     * @param req Żądanie zawierające zaktualizowany obiekt {@link Car}.
     * @throws IOException Błąd strumienia.
     */
    private void handleUpdateCar(ObjectOutputStream out, UpdateCarRequest req) throws IOException {
        UpdateCarResponse response;
        try {
            boolean success = carService.updateCar(req.getCar());
            if (success) {
                response = new UpdateCarResponse(true, "Zaktualizowano dane auta.");
            } else {
                response = new UpdateCarResponse(false, "Nie znaleziono auta o podanym ID.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = new UpdateCarResponse(false, "Serwer nie może połączyć się z bazą danych. Spróbuj później.");
        }
        out.writeObject(response);
        out.flush();
    }
}