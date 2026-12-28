/**
 * Represents an exception that occurs when
 * a requested book is unavailable.
 */
public class BookUnavailableException extends Exception {

    /**
     * Creates a new BookUnavailableException.
     *
     * @param message the description of the exception
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}