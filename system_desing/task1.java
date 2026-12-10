package system_desing;

/**
 * Demonstrates how books are added to two libraries.
 */
public class Task1 {

    /**
     * Creates five books and adds three books to each library.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Book book1 = new Book("The Picture of Dorian Gray", "Oscar Wilde", 12.50);
        Book book2 = new Book("Pride and Prejudice", "Jane Austen", 10.00);
        Book book3 = new Book("1984", "George Orwell", 11.00);
        Book book4 = new Book("The Little Prince", "Antoine de Saint-Exupery", 8.50);
        Book book5 = new Book("The Hobbit", "J. R. R. Tolkien", 15.00);

        Library library1 = new Library("Central Library");
        Library library2 = new Library("University Library");

        library1.addBook(book1);
        library1.addBook(book2);
        library1.addBook(book3);

        library2.addBook(book3);
        library2.addBook(book4);
        library2.addBook(book5);

        library1.showBooks();
        library2.showBooks();
    }
}
