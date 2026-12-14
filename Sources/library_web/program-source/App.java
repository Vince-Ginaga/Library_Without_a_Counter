import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class App {

    private static ArrayList<Book> books = new ArrayList<>();

    // INITIALIZE 50 PROGRAMMING BOOKS
    public static void initializeBooks() {

        if (!books.isEmpty()) {
            return;
        }

        // 1. PROGRAMMING FUNDAMENTALS
        books.add(new Book(1, "Introduction to Programming", "Programming Fundamentals"));
        books.add(new Book(2, "Programming Logic and Design", "Programming Fundamentals"));
        books.add(new Book(3, "Computer Programming Fundamentals", "Programming Fundamentals"));
        books.add(new Book(4, "Starting Out with Programming Logic and Design", "Programming Fundamentals"));
        books.add(new Book(5, "Think Like a Programmer", "Programming Fundamentals"));

        // 2. JAVA PROGRAMMING
        books.add(new Book(6, "Java Programming", "Java Programming"));
        books.add(new Book(7, "Head First Java", "Java Programming"));
        books.add(new Book(8, "Effective Java", "Java Programming"));
        books.add(new Book(9, "Java: The Complete Reference", "Java Programming"));
        books.add(new Book(10, "Core Java Volume I", "Java Programming"));

        // 3. PYTHON PROGRAMMING
        books.add(new Book(11, "Python Crash Course", "Python Programming"));
        books.add(new Book(12, "Automate the Boring Stuff with Python", "Python Programming"));
        books.add(new Book(13, "Learning Python", "Python Programming"));
        books.add(new Book(14, "Think Python", "Python Programming"));
        books.add(new Book(15, "Python for Data Analysis", "Python Programming"));

        // 4. C AND C++ PROGRAMMING
        books.add(new Book(16, "The C Programming Language", "C and C++ Programming"));
        books.add(new Book(17, "C Programming: A Modern Approach", "C and C++ Programming"));
        books.add(new Book(18, "C++ Primer", "C and C++ Programming"));
        books.add(new Book(19, "Programming: Principles and Practice Using C++", "C and C++ Programming"));
        books.add(new Book(20, "Effective Modern C++", "C and C++ Programming"));

        // 5. WEB DEVELOPMENT
        books.add(new Book(21, "HTML and CSS: Design and Build Websites", "Web Development"));
        books.add(new Book(22, "Learning Web Design", "Web Development"));
        books.add(new Book(23, "JavaScript and JQuery", "Web Development"));
        books.add(new Book(24, "Eloquent JavaScript", "Web Development"));
        books.add(new Book(25, "PHP and MySQL Web Development", "Web Development"));

        // 6. DATA STRUCTURES AND ALGORITHMS
        books.add(new Book(26, "Introduction to Algorithms", "Data Structures and Algorithms"));
        books.add(new Book(27, "Data Structures and Algorithms in Java", "Data Structures and Algorithms"));
        books.add(new Book(28, "Grokking Algorithms", "Data Structures and Algorithms"));
        books.add(new Book(29, "Algorithms", "Data Structures and Algorithms"));
        books.add(new Book(30, "The Algorithm Design Manual", "Data Structures and Algorithms"));

        // 7. OBJECT-ORIENTED PROGRAMMING
        books.add(new Book(31, "Head First Object-Oriented Analysis and Design", "Object-Oriented Programming"));
        books.add(new Book(32, "Object-Oriented Programming in C++", "Object-Oriented Programming"));
        books.add(new Book(33, "Applying UML and Patterns", "Object-Oriented Programming"));
        books.add(new Book(34, "Design Patterns", "Object-Oriented Programming"));
        books.add(new Book(35, "Object-Oriented Software Engineering", "Object-Oriented Programming"));

        // 8. SOFTWARE ENGINEERING
        books.add(new Book(36, "Clean Code", "Software Engineering"));
        books.add(new Book(37, "The Pragmatic Programmer", "Software Engineering"));
        books.add(new Book(38, "Code Complete", "Software Engineering"));
        books.add(new Book(39, "Software Engineering", "Software Engineering"));
        books.add(new Book(40, "Refactoring", "Software Engineering"));

        // 9. MOBILE APP DEVELOPMENT
        books.add(new Book(41, "Android Programming: The Big Nerd Ranch Guide", "Mobile App Development"));
        books.add(new Book(42, "Head First Android Development", "Mobile App Development"));
        books.add(new Book(43, "iOS Programming: The Big Nerd Ranch Guide", "Mobile App Development"));
        books.add(new Book(44, "Kotlin Programming: The Big Nerd Ranch Guide", "Mobile App Development"));
        books.add(new Book(45, "Flutter for Beginners", "Mobile App Development"));

        // 10. ARTIFICIAL INTELLIGENCE AND MACHINE LEARNING
        books.add(new Book(46, "Artificial Intelligence: A Modern Approach", "Artificial Intelligence and Machine Learning"));
        books.add(new Book(47, "Hands-On Machine Learning with Scikit-Learn, Keras, and TensorFlow", "Artificial Intelligence and Machine Learning"));
        books.add(new Book(48, "Deep Learning", "Artificial Intelligence and Machine Learning"));
        books.add(new Book(49, "Machine Learning for Beginners", "Artificial Intelligence and Machine Learning"));
        books.add(new Book(50, "Python Machine Learning", "Artificial Intelligence and Machine Learning"));
    }

    // MAIN LIBRARY MENU
    public static void libraryMenu(User user, Scanner scanner) {

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("Welcome, " + user.getName());
            System.out.println("1. Borrow Book / Reserve Book");
            System.out.println("2. Return Book");
            System.out.println("3. Borrowed Book History");
            System.out.println("4. View Report");
            System.out.println("5. Logout");
            System.out.print("Enter Choice: ");

            choice = getChoice(scanner);

            switch (choice) {
                case 1:
                    borrowReserveMenu(user, scanner);
                    break;

                case 2:
                    ReturnBook.returnBook(user, scanner);
                    break;

                case 3:
                    BorrowBookHistory.displayHistory(user);
                    break;

                case 4:
                    Report.displayReport(user);
                    break;

                case 5:
                    System.out.println("Logout successful!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    // BORROW BOOK / RESERVE BOOK MENU
    public static void borrowReserveMenu(User user, Scanner scanner) {

        int choice;

        do {
            System.out.println("\n===== BORROW BOOK / RESERVE BOOK =====");
            System.out.println("1. Available Books");
            System.out.println("2. Search Book");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            choice = getChoice(scanner);

            switch (choice) {
                case 1:
                    availableBooksMenu(scanner);
                    break;

                case 2:
                    searchBookMenu(user, scanner);
                    break;

                case 3:
                    System.out.println("Returning to Library Menu...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    // AVAILABLE BOOKS MENU
    public static void availableBooksMenu(Scanner scanner) {

        int choice;

        do {
            System.out.println("\n===== AVAILABLE BOOKS =====");
            System.out.println("1. All Books");
            System.out.println("2. Sort by Genre");
            System.out.println("3. Back");
            System.out.print("Enter Choice: ");

            choice = getChoice(scanner);

            switch (choice) {
                case 1:
                    displayAllBooks();
                    break;

                case 2:
                    sortByGenre();
                    break;

                case 3:
                    System.out.println("Going back...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    // SEARCH BOOK MENU
    public static void searchBookMenu(User user, Scanner scanner) {

        System.out.println("\n===== SEARCH BOOK =====");
        System.out.print("Enter Book Id: ");

        int bookId = getChoice(scanner);

        if (bookId < 1) {
            System.out.println("Invalid Book ID.");
            return;
        }

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        displayBook(book);

        int choice;

        do {
            System.out.println("\n===== BOOK OPTIONS =====");
            System.out.println("1. Borrow Book");
            System.out.println("2. Reserve Book");
            System.out.println("3. Back");
            System.out.print("Enter Choice: ");

            choice = getChoice(scanner);

            switch (choice) {
                case 1:
                    BorrowBook.borrow(user, book);
                    break;

                case 2:
                    Reservation.reserve(user, book);
                    break;

                case 3:
                    System.out.println("Going back...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    // DISPLAY ALL BOOKS
    private static void displayAllBooks() {

        System.out.println("\n===== ALL 50 PROGRAMMING BOOKS =====");

        for (Book book : books) {
            displayBook(book);
        }

        System.out.println("------------------------------");
        System.out.println("Total Books: " + books.size());
    }

    // SORT BOOKS BY GENRE
    private static void sortByGenre() {

        ArrayList<Book> sortedBooks = new ArrayList<>(books);

        Collections.sort(sortedBooks,
                Comparator.comparing(Book::getGenre)
                        .thenComparing(Book::getTitle));

        String currentGenre = "";

        System.out.println("\n===== BOOKS SORTED BY GENRE =====");

        for (Book book : sortedBooks) {

            if (!book.getGenre().equals(currentGenre)) {
                currentGenre = book.getGenre();

                System.out.println("\n===== " + currentGenre.toUpperCase() + " =====");
            }

            System.out.println(
                    "ID: " + book.getBookId()
                    + " | Title: " + book.getTitle()
                    + " | Status: " + getStatus(book)
            );
        }

        System.out.println("\nTotal Books: " + sortedBooks.size());
    }

    // DISPLAY BOOK INFORMATION
    private static void displayBook(Book book) {

        System.out.println("------------------------------");
        System.out.println("Book ID: " + book.getBookId());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Genre: " + book.getGenre());
        System.out.println("Status: " + getStatus(book));
    }

    // GET BOOK STATUS
    private static String getStatus(Book book) {

        if (!book.getReservedBy().isEmpty()) {
            return "Reserved";
        }

        if (book.isAvailable()) {
            return "Available";
        }

        return "Borrowed";
    }

    // FIND BOOK USING BOOK ID
    private static Book findBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    // READ MENU CHOICE
    static int getChoice(Scanner scanner) {

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
