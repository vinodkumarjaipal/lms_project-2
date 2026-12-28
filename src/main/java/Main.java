import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/** Interactive library demo. All records last for the current session. */
public class Main {
    private final Scanner input = new Scanner(System.in);
    private final LibraryService service = LibraryDatabase.getInstance().getLibraryService();
    private final FineCalculator calculator = new FineCalculator();
    // LibraryService returns counts but has no method for listing titles.
    private final Map<String, Integer> available = new LinkedHashMap<>();
    private final Map<Integer, Loan> active = new LinkedHashMap<>();
    private int nextId = 1;

    private Main() {
    }

    /**
     * Starts the console menu.
     * 
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add book          2. Issue book");
            System.out.println("3. Return book       4. View catalogue");
            System.out.println("5. Check overdue     6. Calculate fine");
            System.out.println("7. Exit");
            System.out.print("Choice: ");
            if (!input.hasNextLine())
                return;
            try {
                switch (input.nextLine().trim()) {
                    case "1" -> addBook();
                    case "2" -> issueBook();
                    case "3" -> returnBook();
                    case "4" -> showCatalogue();
                    case "5" -> checkOverdue();
                    case "6" -> showFine(selectLoan());
                    case "7" -> {
                        return;
                    }
                    default -> System.out.println("Enter a choice from 1 to 7.");
                }
            } catch (BookUnavailableException | IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            } catch (java.util.NoSuchElementException ex) {
                return;
            }
        }
    }

    private String read(String prompt) {
        System.out.print(prompt);
        String value = input.nextLine().trim();
        if (value.isEmpty())
            throw new IllegalArgumentException("Please enter a value.");
        return value;
    }

    private int number(String prompt, int min, int max) {
        try {
            int value = Integer.parseInt(read(prompt));
            if (value >= min && value <= max)
                return value;
        } catch (NumberFormatException ignored) {
            // Show the same range hint for invalid and out-of-range input.
        }
        throw new IllegalArgumentException("Enter a whole number from " + min + " to " + max + ".");
    }

    private void addBook() {
        String title = read("Book title: ");
        int copies = number("Copies to add: ", 1, Integer.MAX_VALUE - available.getOrDefault(title, 0));
        updateCount(title, service.addBook(title, copies));
    }

    private void updateCount(String title, int count) {
        available.put(title, count);
        System.out.println(title + " | Available: " + count);
    }

    private void showCatalogue() {
        if (available.isEmpty())
            System.out.println("Catalogue is empty.");
        available.forEach((title, count) -> System.out.println(title + " | Available: " + count));
    }

    private void issueBook() throws BookUnavailableException {
        String title = read("Book title (exact spelling): ");
        String member = read("Member name: ");
        int daysAgo = number("Issued how many days ago? (0 = today): ", 0, Integer.MAX_VALUE);
        int id = nextId;
        LibraryItem book = LibraryItemFactory.createLibraryItem("book", title, "B-" + id);
        Loan loan = new Loan(book, member, LocalDate.now().minusDays(daysAgo));
        loan.addObserver((item, name) -> System.out.println(
                "[REMINDER] " + name + ", please return " + item
                        + " | Overdue: " + loan.getOverdueDays() + " days"));
        int remaining = service.issueBook(title);
        active.put(id, loan);
        nextId++;
        System.out.println("Loan ID: " + id + " | Due: " + loan.getDueDate());
        updateCount(title, remaining);
    }

    private void checkOverdue() {
        int count = 0;
        for (Loan loan : active.values()) {
            if (loan.isOverdue()) {
                loan.notifyOverdue();
                count++;
            }
        }
        if (count == 0)
            System.out.println("No overdue loans.");
    }

    private Loan selectLoan() {
        if (active.isEmpty())
            throw new IllegalArgumentException("No active loans.");
        active.forEach((id, loan) -> System.out.println(
                id + " | " + loan.getItem() + " | " + loan.getMemberName()
                        + " | Due: " + loan.getDueDate()));
        int id = number("Loan ID: ", 1, nextId - 1);
        Loan loan = active.get(id);
        if (loan == null)
            throw new IllegalArgumentException("This loan is already closed.");
        return loan;
    }

    private void showFine(Loan loan) {
        int days = loan.getOverdueDays();
        System.out.printf(java.util.Locale.ROOT, "Overdue: %d days | Fine: %.2f%n",
                days, calculator.calculateFine(days));
    }

    private void returnBook() {
        Loan loan = selectLoan();
        // Marking a loan returned resets its current overdue days to zero.
        showFine(loan);
        String title = loan.getItem().title;
        if (available.get(title) == Integer.MAX_VALUE)
            throw new IllegalArgumentException("Cannot exceed the catalogue count limit.");
        updateCount(title, service.returnBook(title));
        loan.markReturned();
        active.values().remove(loan);
        System.out.println("Book returned.");
    }
}
