/**
 * Represents a general library item.
 * Provides common properties for books,
 * DVDs and magazines.
 */
public abstract class LibraryItem {

    /** The title of the library item. */
    protected final String title;

    /** The identifier of the library item. */
    protected final String itemId;

    /**
     * Creates a library item with a title and ID.
     *
     * @param title  the title of the item
     * @param itemId the identifier of the item
     */
    protected LibraryItem(String title, String itemId) {
        this.title = title;
        this.itemId = itemId;
    }

    /**
     * Returns the borrowing period of the library item.
     *
     * @return the loan period in days
     */
    public abstract int getLoanPeriodDays();

    /**
     * Returns the title and ID of the library item.
     *
     * @return a formatted string containing title and ID
     */
    @Override
    public String toString() {
        return title + " (" + itemId + ")";
    }
}