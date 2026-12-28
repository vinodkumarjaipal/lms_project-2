import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages library loans and overdue notifications.
 */
public class Loan {

    private final LibraryItem item;
    private final String memberName;
    private final LocalDate issueDate;
    private final LocalDate dueDate;
    private boolean returned;

    private final List<LoanObserver> observers = new ArrayList<>();

    /**
     * Creates a new library loan.
     *
     * @param item       the borrowed library item
     * @param memberName the borrowing member
     * @param issueDate  the date of borrowing
     */
    public Loan(LibraryItem item, String memberName,
            LocalDate issueDate) {

        this.item = item;
        this.memberName = memberName;
        this.issueDate = issueDate;
        this.dueDate = issueDate.plusDays(item.getLoanPeriodDays());
        this.returned = false;
    }

    /**
     * Registers an observer.
     *
     * @param observer the notification observer
     */
    public void addObserver(LoanObserver observer) {
        observers.add(observer);
    }

    /**
     * Checks whether the loan is overdue.
     *
     * @return true if overdue and not returned
     */
    public boolean isOverdue() {
        return !returned && LocalDate.now().isAfter(dueDate);
    }

    /**
     * Calculates the current overdue days.
     *
     * @return the number of overdue days
     */
    public int getOverdueDays() {
        if (!isOverdue()) {
            return 0;
        }

        return (int) ChronoUnit.DAYS.between(
                dueDate, LocalDate.now());
    }

    /**
     * Notifies observers about an overdue loan.
     */
    public void notifyOverdue() {
        if (isOverdue()) {
            for (LoanObserver observer : observers) {
                observer.onOverdue(item, memberName);
            }
        }
    }

    /**
     * Marks the loan as returned.
     */
    public void markReturned() {
        returned = true;
    }

    /** @return the borrowed item */
    public LibraryItem getItem() {
        return item;
    }

    /** @return the member name */
    public String getMemberName() {
        return memberName;
    }

    /** @return the issue date */
    public LocalDate getIssueDate() {
        return issueDate;
    }

    /** @return the due date */
    public LocalDate getDueDate() {
        return dueDate;
    }

    /** @return true if the item has been returned */
    public boolean isReturned() {
        return returned;
    }
}