/**
 * Defines an observer for overdue loan notifications.
 */
@FunctionalInterface
public interface LoanObserver {

    /**
     * Notifies the observer when a loan becomes overdue.
     *
     * @param item       the overdue library item
     * @param memberName the name of the borrowing member
     */
    void onOverdue(LibraryItem item, String memberName);
}