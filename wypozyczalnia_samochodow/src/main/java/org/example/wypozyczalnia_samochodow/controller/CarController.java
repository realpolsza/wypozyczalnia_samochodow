package org.example.wypozyczalnia_samochodow.controller;

import javafx.concurrent.Task;
import model.Car;
import network.Client;
import request.*;
import java.io.File;
import java.nio.file.Files;
import java.util.Collections;
import java.util.List;
import javafx.scene.image.Image;
import java.io.ByteArrayInputStream;

/**
 * Kontroler odpowiedzialny za zarządzanie flotą samochodów.
 * <p>
 * Klasa ta dostarcza metody do pobierania list pojazdów,
 * a także do modyfikacji floty oraz pobierania zdjęć aut.
 * Wszystkie operacje są wykonywane asynchronicznie przy użyciu {@link Task}, aby nie blokować interfejsu JavaFX.
 * </p>
 */
public class CarController {

    /**
     * Domyślny konstruktor kontrolera samochodów.
     */
    public CarController() {
    }

    /**
     * Pobiera listę tylko dostępnych (niewypożyczonych) samochodów.
     *
     * @return {@link Task} zwracający listę dostępnych obiektów {@link Car}.
     */
    public Task<List<Car>> getAvailableCarsTask() {
        return new Task<>() {
            @Override
            protected List<Car> call() throws Exception {
                Client client = new Client();
                GetAvailableCarsResponse response = (GetAvailableCarsResponse) client.sendRequest(new GetAvailableCarsRequest());
                return (response != null && response.isSuccess()) ? response.getCars() : Collections.emptyList();
            }
        };
    }

    /**
     * Pobiera listę wszystkich samochodów.
     *
     * @return {@link Task} zwracający pełną listę obiektów {@link Car}.
     */
    public Task<List<Car>> getAllCarsTask() {
        return new Task<>() {
            @Override
            protected List<Car> call() throws Exception {
                Client client = new Client();
                GetAllCarsResponse response = (GetAllCarsResponse) client.sendRequest(new GetAllCarsRequest());
                return (response != null && response.isSuccess()) ? response.getCars() : Collections.emptyList();
            }
        };
    }

    /**
     * Wyszukuje samochody na podstawie podanej frazy.
     *
     * @param query Fraza wyszukiwania.
     * @return {@link Task} zwracający listę samochodów pasujących do zapytania.
     */
    public Task<List<Car>> searchCarsTask(String query) {
        return new Task<>() {
            @Override
            protected List<Car> call() throws Exception {
                Client client = new Client();
                FindCarsResponse resp = (FindCarsResponse) client.sendRequest(new FindCarsRequest(query));
                return (resp != null && resp.isSuccess()) ? resp.getCars() : Collections.emptyList();
            }
        };
    }

    /**
     * Usuwa wybrany samochód z bazy danych.
     *
     * @param car Obiekt samochodu do usunięcia.
     * @return {@link Task} zwracający true, jeśli operacja się powiodła.
     */
    public Task<Boolean> deleteCarTask(Car car) {
        return new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                Client client = new Client();
                DeleteCarResponse response = (DeleteCarResponse) client.sendRequest(new DeleteCarRequest(car));
                return response != null && response.isSuccess();
            }
        };
    }

    /**
     * Dodaje nowy samochód do floty wraz z opcjonalnym zdjęciem.
     * <p>
     * Metoda wczytuje plik graficzny do tablicy bajtów i wysyła go razem z danymi samochodu do serwera.
     * </p>
     *
     * @param car Obiekt {@link Car} z danymi nowego pojazdu.
     * @param imageFile Plik ze zdjęciem (może być null, jeśli brak zdjęcia).
     * @return {@link Task} zwracający true, jeśli dodawanie zakończyło się sukcesem.
     */
    public Task<Boolean> addCarTask(Car car, File imageFile) {
        return new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                byte[] fileContent = null;
                String fileName = null;
                if (imageFile != null) {
                    fileContent = Files.readAllBytes(imageFile.toPath());
                    fileName = imageFile.getName();
                }
                Client client = new Client();
                AddCarResponse response = (AddCarResponse) client.sendRequest(new AddCarRequest(car, fileContent, fileName));
                return response != null && response.isSuccess();
            }
        };
    }

    /**
     * Aktualizuje dane istniejącego samochodu.
     *
     * @param car Obiekt {@link Car} z zaktualizowanymi danymi.
     * @return {@link Task} zwracający true, jeśli edycja się powiodła.
     */
    public Task<Boolean> updateCarTask(Car car) {
        return new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                Client client = new Client();
                Object response = client.sendRequest(new UpdateCarRequest(car));
                return response instanceof UpdateCarResponse res && res.isSuccess();
            }
        };
    }

    /**
     * Pobiera zdjęcie samochodu z serwera.
     *
     * @param imageName Nazwa pliku zdjęcia na serwerze.
     * @return {@link Task} zwracający obiekt {@link Image} gotowy do wyświetlenia
     * lub null w przypadku błędu/braku zdjęcia.
     */
    public Task<Image> getCarImageTask(String imageName) {
        return new Task<>() {
            @Override
            protected Image call() throws Exception {
                Client client = new Client();
                GetCarImageResponse response = (GetCarImageResponse) client.sendRequest(new GetCarImageRequest(imageName));
                if (response != null && response.isSuccess() && response.getImageData() != null) {
                    return new Image(new ByteArrayInputStream(response.getImageData()));
                }
                return null;
            }
        };
    }
}