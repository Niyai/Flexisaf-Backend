import java.util.ArrayList;
import java.util.List;

// Step 1: Define the Book class
class Book {
    // Encapsulation: Private attributes
    private String title;
    private String author;
    private String isbn;

    // Constructor: To initialize the object's state
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Getters: Public methods to access private data
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }

    @Override
    public String toString() {
        return "'" + title + "' by " + author + " (ISBN: " + isbn + ")";
    }
}

// Step 2: Define a class to manage the collection
class Library {
    // Composition: Library contains a list of Book objects
    private List<Book> collection;

    public Library() {
        this.collection = new ArrayList<>();
    }

    // Method to add a book to the collection
    public void addBook(Book book) {
        collection.add(book);
        System.out.println("Added: " + book.getTitle());
    }

    // Method to remove a book from the collection by ISBN
    public void removeBook(String isbn) {
        boolean removed = collection.removeIf(book -> book.getIsbn().equals(isbn));
        if (removed) {
            System.out.println("Removed book with ISBN: " + isbn);
        } else {
            System.out.println("Book with ISBN " + isbn + " not found.");
        }
    }

    // Method to display all books
    public void displayBooks() {
        System.out.println("\n--- Current Library Collection ---");
        for (Book b : collection) {
            System.out.println(b);
        }
    }
}

// Step 3: Main class to run the program
public class Main {
    public static void main(String[] args) {
        // Create an instance of the Library
        Library myLibrary = new Library();

        // Create instances of Book objects
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565");
        Book book2 = new Book("1984", "George Orwell", "9780451524935");

        // Use the Library methods to manage the collection
        myLibrary.addBook(book1);
        myLibrary.addBook(book2);

        myLibrary.displayBooks();

        // Remove a book
        myLibrary.removeBook("9780743273565");

        myLibrary.displayBooks();
    }
}