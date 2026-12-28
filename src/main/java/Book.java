/**
 * Represents a book in the library.
 * A book can be borrowed for 14 days.
 */
public class Book extends LibraryItem {

    /**
     * Creates a new book.
     *
     * @param title  the title of the book
     * @param itemId the identifier of the book
     */
    public Book(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Returns the loan period for a book.
     *
     * @return 14 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 14;
    }
}