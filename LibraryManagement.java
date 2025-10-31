import java.util.ArrayList;
import java.util.Scanner;

// Book class (Blueprint for book objects)
class Book {
    private String title;
    private String author;
    private int year;

    // Constructor
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return " Title: " + title + ", Author: " + author + ", Year: " + year;
    }
}

// Library Management System
public class LibraryManagement {
    private static ArrayList<Book> books = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    // Add new book
    public static void addBook() {
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();
        System.out.print("Enter Year: ");
        int year = sc.nextInt();
        sc.nextLine(); // consume newline
        books.add(new Book(title, author, year));
        System.out.println(" Book added successfully!");
    }

    // Display all books
    public static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println(" No books available in the library.");
        } else {
            System.out.println(" List of Books:");
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    // Search a book by title
    public static void searchBook() {
        System.out.print("Enter title to search: ");
        String title = sc.nextLine();
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println(" Book Found: " + b);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println(" Book not found!");
        }
    }

    // Remove a book by title
    public static void removeBook() {
        System.out.print("Enter title to remove: ");
        String title = sc.nextLine();
        boolean removed = books.removeIf(b -> b.getTitle().equalsIgnoreCase(title));
        if (removed) {
            System.out.println(" Book removed successfully!");
        } else {
            System.out.println(" Book not found!");
        }
    }

    // Main menu
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=====  Library Management System =====");
            System.out.println("1. Add New Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addBook();
                case 2 -> displayBooks();
                case 3 -> searchBook();
                case 4 -> removeBook();
                case 5 -> System.out.println(" Exiting... Goodbye!");
                default -> System.out.println(" Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}