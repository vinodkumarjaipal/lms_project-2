/**
 * Represents a magazine in the library.
 * A magazine can be borrowed for 3 days.
 */
public class Magazine extends LibraryItem {

    /**
     * Creates a new magazine.
     *
     * @param title  the title of the magazine
     * @param itemId the identifier of the magazine
     */
    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Returns the loan period for a magazine.
     *
     * @return 3 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 3;
    }
}