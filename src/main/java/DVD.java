/**
 * Represents a DVD in the library.
 * A DVD can be borrowed for 7 days.
 */
public class DVD extends LibraryItem {

    /**
     * Creates a new DVD.
     *
     * @param title  the title of the DVD
     * @param itemId the identifier of the DVD
     */
    public DVD(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Returns the loan period for a DVD.
     *
     * @return 7 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}