import java.util.HashMap;
import java.util.Map;

/**
 * Provides services for adding, issuing
 * and returning library books.
 */
public class LibraryService {

    /** Stores book titles and available copies. */
    private final Map<String, Integer> catalogue = new HashMap<>();

    /**
     * Creates a library service with an empty catalogue.
     */
    public LibraryService() {
    }

    /**
     * Adds copies of a book to the catalogue.
     *
     * @param title  the title of the book
     * @param copies the number of copies to add
     * @return the total available copies of the given title
     */
    public int addBook(String title, int copies) {
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Issues one copy of the given title.
     *
     * @param title the title of the book to issue
     * @return the number of copies remaining after the issue
     * @throws BookUnavailableException if the title does not
     *                                  exist or no copies are available
     */
    public int issueBook(String title)
            throws BookUnavailableException {

        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException(
                    "'" + title + "' has no copies available.");
        }

        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Increases the available copies of a title by one.
     * Creates a catalogue entry if the title is absent.
     *
     * @param title the title of the returned book
     * @return the number of available copies after return
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }
}