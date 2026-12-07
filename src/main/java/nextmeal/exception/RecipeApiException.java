package nextmeal.exception;

public class RecipeApiException extends Exception {

    public RecipeApiException(String message, Throwable cause) {
        super(message, cause);
    }

    public RecipeApiException(String message) {
        super(message);
    }
}
