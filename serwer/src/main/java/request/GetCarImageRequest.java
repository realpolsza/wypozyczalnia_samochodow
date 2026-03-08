package request;

import java.io.Serializable;

/**
 * Żądanie pobrania pliku graficznego (zdjęcia samochodu) z serwera.
 */
public class GetCarImageRequest implements Serializable {
    /** Nazwa pliku do pobrania. */
    private String imageName;
    private static final long serialVersionUID = 1L;

    /**
     * Konstruktor żądania.
     * @param imageName Nazwa pliku zapisanego na serwerze.
     */
    public GetCarImageRequest(String imageName) {
        this.imageName = imageName;
    }

    public String getImageName() {
        return imageName;
    }
}