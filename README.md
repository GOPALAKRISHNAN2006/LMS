# 📚 Library Management System (Java Console Project)

A simple **Library Management System** built using **Java and Object-Oriented Programming (OOP) concepts** with **MongoDB** for data persistence.  
This project allows you to **add, issue, return, and display books** in a library through a console-based menu-driven program.

---

## 🚀 Features
- ➕ Add new books with ID, Title, and Author
- 📖 Display all available books with their status (Available / Issued)
- ✅ Issue a book by its ID
- 🔄 Return a book by its ID
- 💾 Data persisted in MongoDB
- 🚪 Exit the program safely

---

## 🛠️ Technologies Used
- **Java 11+** (Core + OOP)
- **MongoDB** (for data persistence)
- **MongoDB Java Driver 4.11.1**
- **ArrayList** (for storing books dynamically)
- **Scanner** (for user input)

---

## 📋 Prerequisites

Before running this project, make sure you have:

1. **Java JDK 11 or higher** installed
   ```bash
   java -version
   ```

2. **MongoDB** installed and running locally on the default port (27017)
   - Download from: https://www.mongodb.com/try/download/community
   - Start MongoDB service before running the application

---

## 🚀 How to Run

### Option 1: Using Command Line (Recommended)

1. **Navigate to the project directory:**
   ```bash
   cd LMS-main
   ```

2. **Compile the project:**
   ```bash
   javac -cp ".;lib/*" LibraryManagementSystem.java
   ```
   > On Linux/Mac, use `:` instead of `;`:
   > ```bash
   > javac -cp ".:lib/*" LibraryManagementSystem.java
   > ```

3. **Run the application:**
   ```bash
   java -cp ".;lib/*" LibraryManagementSystem
   ```
   > On Linux/Mac:
   > ```bash
   > java -cp ".:lib/*" LibraryManagementSystem
   > ```

### Option 2: Using Maven

If you have Maven installed:

```bash
mvn compile exec:java -Dexec.mainClass="LibraryManagementSystem"
```

Or build and run the JAR:

```bash
mvn clean package
java -jar target/library-management-system-1.0-SNAPSHOT.jar
```

---

## 📂 Project Structure

```
LMS-main/
├── LibraryManagementSystem.java   # Main application file
├── pom.xml                         # Maven configuration
├── README.md                       # This file
└── lib/                            # MongoDB driver dependencies
    ├── bson-4.11.1.jar
    ├── mongodb-driver-core-4.11.1.jar
    └── mongodb-driver-sync-4.11.1.jar
```

---

## 📖 Usage

Once the application starts, you'll see a menu:

```
===== Library Management System =====
1. Add Book
2. Display Books
3. Issue Book
4. Return Book
5. Exit
Enter your choice:
```

- **Add Book**: Enter book ID, title, and author to add a new book
- **Display Books**: View all books in the library with their status
- **Issue Book**: Mark a book as issued by entering its ID
- **Return Book**: Return an issued book by entering its ID
- **Exit**: Close the application

---

## 🗄️ Database

The application connects to MongoDB at `mongodb://localhost:27017` and uses:
- **Database**: `library`
- **Collection**: `books`

---

## 📝 License

This project is open source and available for educational purposes.
