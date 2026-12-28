/**
 * Creates library items based on their type.
 */
public class LibraryItemFactory {

    /**
     * Creates a library item factory.
     */
    public LibraryItemFactory() {
    }

    /**
     * Creates a Book, DVD or Magazine object.
     *
     * @param itemType the type of library item
     * @param title    the title of the item
     * @param itemId   the identifier of the item
     * @return the corresponding LibraryItem object
     * @throws IllegalArgumentException if the item type
     *                                  is unsupported
     * @throws NullPointerException     if itemType is null
     */
    public static LibraryItem createLibraryItem(
            String itemType, String title, String itemId) {

        return switch (itemType.toLowerCase()) {
            case "book" -> new Book(title, itemId);
            case "dvd" -> new DVD(title, itemId);
            case "magazine" -> new Magazine(title, itemId);
            default -> throw new IllegalArgumentException(
                    "Unknown item type: " + itemType);
        };
    }

    /**
     * Demonstrates the creation of a DVD.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {

        LibraryItem item = createLibraryItem(
                "dvd", "The Matrix", "D-014");

        System.out.println(item.getClass().getSimpleName()
                + " -> " + item.getLoanPeriodDays() + " days");
    }
}