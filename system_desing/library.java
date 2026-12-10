package system_desing;

/**
 * Represents a library that stores books in an array.
 */
public class Library {
    protected String libraryName;
    private Book[] books = new Book[10];
    private int bookCount = 0;

    /**
     * Creates a library with the given name.
     *
     * @param libraryName the name of the library
     */
    public Library(String libraryName) {
        this.libraryName = libraryName;
    }

    /**
     * Adds a book to the library if there is enough space.
     *
     * @param book the book to add
     */
    public void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
        } else {
            System.out.println("The library is full.");
        }
    }

    /**
     * Prints the name of the library and its books.
     */
    void showBooks() {
        System.out.println("Library: " + libraryName);

        for (int i = 0; i < bookCount; i++) {
            System.out.println(books[i].getTitle() + " - "
                    + books[i].getAuthor() + " - $" + books[i].getPrice());
        }
        System.out.println();
    }
}
