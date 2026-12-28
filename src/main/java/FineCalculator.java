/**
 * Calculates overdue fines for library items.
 */
public class FineCalculator {

    private static final int GRACE_PERIOD_DAYS = 5;
    private static final double FINE_PER_DAY = 0.5;
    private static final double MAX_FINE = 20.0;

    /**
     * Creates a fine calculator.
     */
    public FineCalculator() {
    }

    /**
     * Calculates the fine for an overdue item.
     *
     * @param daysOverdue the number of overdue days
     * @return the calculated fine
     */
    public double calculateFine(int daysOverdue) {

        int chargeableDays = chargeableDays(daysOverdue);

        double fine = chargeableDays * FINE_PER_DAY;

        return capFine(fine);
    }

    /**
     * Calculates days after the grace period.
     *
     * @param daysOverdue the number of overdue days
     * @return the number of chargeable days
     */
    private int chargeableDays(int daysOverdue) {
        return Math.max(0, daysOverdue - GRACE_PERIOD_DAYS);
    }

    /**
     * Limits the fine to the maximum allowed amount.
     *
     * @param fine the calculated fine
     * @return the capped fine
     */
    private double capFine(double fine) {
        return Math.min(fine, MAX_FINE);
    }
}