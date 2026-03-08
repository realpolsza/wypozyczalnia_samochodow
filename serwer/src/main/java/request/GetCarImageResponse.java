package request;

import java.io.Serializable;

/**
 * Odpowiedź serwera zawierająca dane binarne zdjęcia samochodu.
 * <p>
 * Przesyłana w odpowiedzi na {@link GetCarImageRequest}.
 * </p>
 */
public class GetCarImageResponse implements Serializable {
    /** Flaga sukcesu. */
    private boolean success;

    /** Tablica bajtów reprezentująca obraz. */
    private byte[] imageData;

    /** Komunikat błędu w przypadku niepowodzenia. */
    private String message;

    private static final long serialVersionUID = 1L;

    /**
     * Tworzy odpowiedź z danymi obrazu.
     *
     * @param success Wynik operacji.
     * @param imageData Dane binarne pliku.
     * @param message Komunikat.
     */
    public GetCarImageResponse(boolean success, byte[] imageData, String message) {
        this.success = success;
        this.imageData = imageData;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public byte[] getImageData() { return imageData; }
    public String getMessage() { return message; }
}