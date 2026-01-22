import java.util.ArrayList;
import java.util.Scanner;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;

// Class representing a Book
class Book {
    private int id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public Book(int id, String title, String author, boolean isIssued) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = isIssued;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }

    public void issueBook() { this.isIssued = true; }
    public void returnBook() { this.isIssued = false; }

    public void displayBook() {
        System.out.println("ID: " + id + " | Title: " + title + " | Author: " + author + 
                          " | Status: " + (isIssued ? "Issued" : "Available"));
    }

    // Convert Book to MongoDB Document
    public Document toDocument() {
        return new Document("id", id)
                .append("title", title)
                .append("author", author)
                .append("isIssued", isIssued);
    }

    // Create Book from MongoDB Document
    public static Book fromDocument(Document doc) {
        return new Book(
            doc.getInteger("id"),
            doc.getString("title"),
            doc.getString("author"),
            doc.getBoolean("isIssued", false)
        );
    }
}

// Class representing the Library with MongoDB connection
class Library {
    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> booksCollection;

    // MongoDB connection settings
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "library_db";
    private static final String COLLECTION_NAME = "books";

    public Library() {
        try {
            // Connect to MongoDB
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DATABASE_NAME);
            booksCollection = database.getCollection(COLLECTION_NAME);
            System.out.println("✅ Connected to MongoDB successfully!");
        } catch (Exception e) {
            System.out.println("❌ Failed to connect to MongoDB: " + e.getMessage());
            System.exit(1);
        }
    }

    // Close MongoDB connection
    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("✅ MongoDB connection closed.");
        }
    }

    // Add a new book
    public void addBook(Book book) {
        try {
            // Check if book with same ID already exists
            Document existing = booksCollection.find(Filters.eq("id", book.getId())).first();
            if (existing != null) {
                System.out.println("❌ Book with ID " + book.getId() + " already exists!");
                return;
            }
            booksCollection.insertOne(book.toDocument());
            System.out.println("✅ Book added successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error adding book: " + e.getMessage());
        }
    }

    // Display all books
    public void displayBooks() {
        try {
            ArrayList<Book> books = new ArrayList<>();
            for (Document doc : booksCollection.find()) {
                books.add(Book.fromDocument(doc));
            }
            
            if (books.isEmpty()) {
                System.out.println("❌ No books in the library!");
                return;
            }
            for (Book book : books) {
                book.displayBook();
            }
        } catch (Exception e) {
            System.out.println("❌ Error displaying books: " + e.getMessage());
        }
    }

    // Issue a book
    public void issueBook(int id) {
        try {
            Document bookDoc = booksCollection.find(Filters.eq("id", id)).first();
            if (bookDoc != null) {
                if (!bookDoc.getBoolean("isIssued", false)) {
                    booksCollection.updateOne(
                        Filters.eq("id", id),
                        Updates.set("isIssued", true)
                    );
                    System.out.println("✅ Book issued successfully!");
                } else {
                    System.out.println("❌ Book already issued!");
                }
            } else {
                System.out.println("❌ Book not found!");
            }
        } catch (Exception e) {
            System.out.println("❌ Error issuing book: " + e.getMessage());
        }
    }

    // Return a book
    public void returnBook(int id) {
        try {
            Document bookDoc = booksCollection.find(Filters.eq("id", id)).first();
            if (bookDoc != null) {
                if (bookDoc.getBoolean("isIssued", false)) {
                    booksCollection.updateOne(
                        Filters.eq("id", id),
                        Updates.set("isIssued", false)
                    );
                    System.out.println("✅ Book returned successfully!");
                } else {
                    System.out.println("❌ Book was not issued!");
                }
            } else {
                System.out.println("❌ Book not found!");
            }
        } catch (Exception e) {
            System.out.println("❌ Error returning book: " + e.getMessage());
        }
    }
}

// Main class
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        // Add shutdown hook to close MongoDB connection
        Runtime.getRuntime().addShutdownHook(new Thread(() -> library.close()));

        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();
                    library.issueBook(issueId);
                    break;

                case 4:
                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId);
                    break;

                case 5:
                    System.out.println("🚪 Exiting... Thank you!");
                    library.close();
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
