package ialsaudi.exception;

public class AnimeNotFoundException extends RuntimeException {
    public AnimeNotFoundException(Long id) {
        super("Anime with ID: " + id + " doesn't exist :(");
    }
}
