package system_desing;

/**
 * Represents a book with a title, an author and a price.
 */
public class Book {
    private String title;
    private String author;
    private double price;

    /**
     * Creates a book with the given information.
     *
     * @param title the title of the book
     * @param author the author of the book
     * @param price the price of the book
     */
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
