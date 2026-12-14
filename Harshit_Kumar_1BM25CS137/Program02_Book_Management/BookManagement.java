class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("ID: " + bookId + ", Title: " + title
                + ", Author: " + author + ", Price: Rs. " + price);
    }

    boolean search(int id) {
        return bookId == id;
    }

    boolean search(String name) {
        return title.equalsIgnoreCase(name);
    }

    Book costlier(Book other) {
        return (this.price >= other.price) ? this : other;
    }
}

public class BookManagement {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Complete Reference", "Herbert Schildt", 899);
        Book b2 = new Book(102, "Programming with Java", "E. Balagurusamy", 550);
        Book b3 = new Book(103, "Think Java", "Allen Downey", 450);
        Book[] books = {b1, b2, b3};

        System.out.println("--- Book Details ---");
        for (Book b : books) {
            b.display();
        }

        System.out.println("\n--- Search by Book ID: 102 ---");
        for (Book b : books) {
            if (b.search(102)) {
                b.display();
            }
        }

        System.out.println("\n--- Search by Title: Think Java ---");
        for (Book b : books) {
            if (b.search("Think Java")) {
                b.display();
            }
        }

        System.out.println("\n--- Costlier of Book 101 and Book 102 ---");
        b1.costlier(b2).display();

        System.out.println("\nTotal books created: " + Book.totalBooks);
    }
}
