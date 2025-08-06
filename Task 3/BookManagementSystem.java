import java.util.Scanner;

// Book Class
class Book {
    private int bookID;
    private String title;
    private String author;
    private boolean isAvailable;

    // Constructor
    public Book(int bookID, String title, String author, boolean isAvailable) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    // Getters & Setters
    public int getBookID() {
        return bookID;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookID + ", Title: " + title + ", Author: " + author + ", Available: " + isAvailable);
    }
}

// Library Class
class Library {
    private Book[] books;
    private int count;

    public Library() {
        books = new Book[5]; // 5 books max
        count = 0;
    }

    // Add Book
    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
        } else {
            System.out.println("Library is full!");
        }
    }

    // Replace Book (by ID)
    public void replaceBook(int bookID, String newTitle, String newAuthor) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookID() == bookID) {
                books[i].setTitle(newTitle);
                books[i].setAuthor(newAuthor);
                System.out.println("Book replaced successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Search Book
    public void searchBook(int bookID) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookID() == bookID) {
                System.out.println("Book Found:");
                books[i].displayBook();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    // Display All Books
    public void displayBooks() {
        if (count == 0) {
            System.out.println("No books in library.");
        }
        for (int i = 0; i < count; i++) {
            books[i].displayBook();
        }
    }
}

// Main class
public class BookManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n1. Add Book\n2. Replace Book\n3. Search Book\n4. Display All Books\n5. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Is Available (true/false): ");
                    boolean avail = sc.nextBoolean();
                    Book newBook = new Book(id, title, author, avail);
                    library.addBook(newBook);
                    break;

                case 2:
                    System.out.print("Enter Book ID to Replace: ");
                    int rid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Title: ");
                    String newTitle = sc.nextLine();
                    System.out.print("Enter New Author: ");
                    String newAuthor = sc.nextLine();
                    library.replaceBook(rid, newTitle, newAuthor);
                    break;

                case 3:
                    System.out.print("Enter Book ID to Search: ");
                    int sid = sc.nextInt();
                    library.searchBook(sid);
                    break;

                case 4:
                    library.displayBooks();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
