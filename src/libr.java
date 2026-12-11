class Book {
    private int bookId;
    private String title;
    private String author;
    private double price;

    // Constructor
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;

        if (price >= 0) {
            this.price = price;
        } else {
            this.price = 0;
        }
    }

    // Getters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    // Setter for price
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative.");
        }
    }
}

public class libr {
    public static void main(String[] args) {

        Book b = new Book(101, "Java Programming",
                         "James Gosling", 500);

        System.out.println("Book ID: " + b.getBookId());
        System.out.println("Title: " + b.getTitle());
        System.out.println("Author: " + b.getAuthor());
        System.out.println("Price: " + b.getPrice());

        b.setPrice(600);

        System.out.println("\nUpdated Price: " + b.getPrice());

        b.setPrice(-100);
    }
}