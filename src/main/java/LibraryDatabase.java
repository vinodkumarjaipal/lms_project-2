/**
 * Provides a single shared instance of the
 * Library Management System database.
 */
public class LibraryDatabase {

    private static LibraryDatabase instance;

    private final LibraryService libraryService;

    /**
     * Initializes the shared library service.
     */
    private LibraryDatabase() {
        libraryService = new LibraryService();
    }

    /**
     * Returns the shared database instance.
     *
     * @return the singleton LibraryDatabase instance
     */
    public static synchronized LibraryDatabase getInstance() {

        if (instance == null) {
            instance = new LibraryDatabase();
        }

        return instance;
    }

    /**
     * Returns the shared library service.
     *
     * @return the library service
     */
    public LibraryService getLibraryService() {
        return libraryService;
    }
}