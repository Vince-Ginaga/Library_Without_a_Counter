package edu.library.service;

import edu.library.model.Book;
import edu.library.model.LibraryUser;
import edu.library.model.ReservationRecord;
import edu.library.model.TransactionRecord;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class LibraryService {
    private final List<Book> books = new ArrayList<>();
    private final List<LibraryUser> users = new ArrayList<>();
    private final List<TransactionRecord> transactions = new ArrayList<>();
    private final List<ReservationRecord> reservations = new ArrayList<>();
    private final AtomicInteger userIds = new AtomicInteger(1);
    private final AtomicInteger transactionIds = new AtomicInteger(1);
    private final AtomicInteger bookIds = new AtomicInteger(1);
    private final AtomicInteger reservationIds = new AtomicInteger(1);

    public LibraryService() { seedBooks(); }

    private void seedBooks() {
        String[][] entries = {
            {"The Diary of a Young Girl", "Anne Frank", "History"},
            {"Guns, Germs, and Steel", "Jared Diamond", "History"},
            {"The Wright Brothers", "David McCullough", "History"},
            {"A People's History of the United States", "Howard Zinn", "History"},
            {"The Silk Roads", "Peter Frankopan", "History"},
            {"A Brief History of Time", "Stephen Hawking", "Science"},
            {"The Selfish Gene", "Richard Dawkins", "Science"},
            {"Cosmos", "Carl Sagan", "Science"},
            {"The Gene: An Intimate History", "Siddhartha Mukherjee", "Science"},
            {"The Immortal Life of Henrietta Lacks", "Rebecca Skloot", "Science"},
            {"How to Solve It", "George Pólya", "Mathematics"},
            {"The Art of Mathematics", "Béla Bollobás", "Mathematics"},
            {"Introduction to Linear Algebra", "Gilbert Strang", "Mathematics"},
            {"Calculus", "James Stewart", "Mathematics"},
            {"The Joy of x", "Steven Strogatz", "Mathematics"},
            {"Java: The Complete Reference", "Herbert Schildt", "Programming and IT"},
            {"Clean Code", "Robert C. Martin", "Programming and IT"},
            {"Python Crash Course", "Eric Matthes", "Programming and IT"},
            {"The Pragmatic Programmer", "Andrew Hunt and David Thomas", "Programming and IT"},
            {"Computer Networking: A Top-Down Approach", "James Kurose and Keith Ross", "Programming and IT"},
            {"The Elements of Style", "William Strunk Jr. and E. B. White", "Communication"},
            {"On Writing Well", "William Zinsser", "Communication"},
            {"Made to Stick", "Chip Heath and Dan Heath", "Communication"},
            {"Talk Like TED", "Carmine Gallo", "Communication"},
            {"The Art of Public Speaking", "Stephen Lucas", "Communication"},
            {"Pride and Prejudice", "Jane Austen", "Literature"},
            {"To Kill a Mockingbird", "Harper Lee", "Literature"},
            {"The Great Gatsby", "F. Scott Fitzgerald", "Literature"},
            {"Noli Me Tangere", "José Rizal", "Literature"},
            {"The Little Prince", "Antoine de Saint-Exupéry", "Literature"},
            {"The Story of Art", "E. H. Gombrich", "Arts and Culture"},
            {"Ways of Seeing", "John Berger", "Arts and Culture"},
            {"The Art Book", "Phaidon Editors", "Arts and Culture"},
            {"A World History of Art", "Hugh Honour and John Fleming", "Arts and Culture"},
            {"Filipino Heritage", "Gilda Cordero-Fernando", "Arts and Culture"},
            {"The Lean Startup", "Eric Ries", "Business and Economics"},
            {"The Intelligent Investor", "Benjamin Graham", "Business and Economics"},
            {"Freakonomics", "Steven D. Levitt and Stephen J. Dubner", "Business and Economics"},
            {"Thinking, Fast and Slow", "Daniel Kahneman", "Business and Economics"},
            {"The Wealth of Nations", "Adam Smith", "Business and Economics"},
            {"Pedagogy of the Oppressed", "Paulo Freire", "Education"},
            {"How Learning Works", "Susan A. Ambrose et al.", "Education"},
            {"The First Days of School", "Harry K. Wong and Rosemary T. Wong", "Education"},
            {"Mindset", "Carol S. Dweck", "Education"},
            {"The Courage to Teach", "Parker J. Palmer", "Education"},
            {"The World Almanac", "Multiple contributors", "General Knowledge"},
            {"The Book of Why", "Judea Pearl and Dana Mackenzie", "General Knowledge"},
            {"Factfulness", "Hans Rosling", "General Knowledge"},
            {"The Guinness World Records", "Guinness World Records", "General Knowledge"},
            {"The Knowledge Book", "National Geographic", "General Knowledge"}
        };
        for (int index = 0; index < entries.length; index++) {
            int copies = 2 + (index % 2);
            books.add(new Book(bookIds.getAndIncrement(), entries[index][0],
                    entries[index][1], entries[index][2], copies));
        }
    }

    public List<Book> getBooks() { return List.copyOf(books); }
    public List<String> getCategories() {
        return books.stream().map(Book::getCategory).distinct().sorted().toList();
    }

    public List<Book> search(String query, String category, String status) {
        return books.stream()
            .filter(book -> matchesQuery(book, query))
            .filter(book -> category == null || category.isBlank() || book.getCategory().equals(category))
            .filter(book -> matchesStatus(book, status))
            .collect(Collectors.toList());
    }

    private boolean matchesQuery(Book book, String query) {
        if (query == null || query.isBlank()) return true;
        String term = query.toLowerCase(Locale.ROOT);
        return book.getTitle().toLowerCase(Locale.ROOT).contains(term)
            || book.getAuthor().toLowerCase(Locale.ROOT).contains(term)
            || book.getCategory().toLowerCase(Locale.ROOT).contains(term);
    }

    private boolean matchesStatus(Book book, String status) {
        if (status == null || status.isBlank()) return true;
        if (status.equals("Borrowed")) return book.getBorrowedCopies() > 0;
        if (status.equals("Available")) return book.isAvailable();
        return book.getStatus().equals(status);
    }

    public Book findBook(int id) {
        return books.stream().filter(book -> book.getBookId() == id).findFirst().orElse(null);
    }

    public synchronized String register(String role, String id, String name, String password) {
        if (blank(id) || blank(name) || blank(password)) return "Please complete all fields.";
        if (!"STUDENT".equals(role) && !"LIBRARIAN".equals(role)) return "Invalid account role.";
        if (users.stream().anyMatch(user -> user.getUsername().equalsIgnoreCase(id.trim()))) {
            return "This ID is already registered.";
        }
        users.add(new LibraryUser(userIds.getAndIncrement(), name.trim(), id.trim(), password, role));
        return "Account created. You can now sign in.";
    }

    public LibraryUser login(String id, String password, String role) {
        if (blank(id) || blank(password) || blank(role)) return null;
        return users.stream()
            .filter(user -> user.getUsername().equalsIgnoreCase(id.trim()))
            .filter(user -> user.passwordMatches(password))
            .filter(user -> user.getRole().equals(role))
            .findFirst().orElse(null);
    }

    public synchronized String borrow(LibraryUser user, int bookId) {
        Book book = findBook(bookId);
        if (book == null) return "Book not found.";
        if (hasActiveCopy(user, bookId)) return "You already have this book borrowed or awaiting return inspection.";
        if (!book.isAvailable()) return "No copies are currently available. You may reserve this book.";
        if (countBorrowed(user) >= 3) return "You have reached the 3-book borrowing limit.";
        book.borrowCopy();
        transactions.add(new TransactionRecord(transactionIds.getAndIncrement(), user, book));
        return "Borrowing successful.";
    }

    private boolean hasActiveCopy(LibraryUser user, int bookId) {
        return transactions.stream().anyMatch(record -> record.getUser().getUserId() == user.getUserId()
            && record.getBook().getBookId() == bookId
            && (record.getStatus().equals("Borrowed") || record.getStatus().equals("Pending Inspection")));
    }

    public synchronized String reserve(LibraryUser user, int bookId) {
        Book book = findBook(bookId);
        if (book == null) return "Book not found.";
        if (book.isAvailable()) return "A copy is available. You can borrow it instead of reserving.";
        if (hasActiveCopy(user, bookId)) return "You already have this book borrowed.";
        boolean exists = reservations.stream().anyMatch(item -> item.getUser().getUserId() == user.getUserId()
            && item.getBook().getBookId() == bookId && item.isWaiting());
        if (exists) return "You already reserved this book.";
        reservations.add(new ReservationRecord(reservationIds.getAndIncrement(), user, book));
        return "Reservation request saved.";
    }

    public List<TransactionRecord> getCurrentlyBorrowedBooks() {
        return transactions.stream().filter(item -> item.getStatus().equals("Borrowed")).toList();
    }
    public List<ReservationRecord> getReservations(LibraryUser user) {
        return reservations.stream().filter(item -> item.getUser().getUserId() == user.getUserId()).toList();
    }
    public List<TransactionRecord> getHistory(LibraryUser user) {
        return transactions.stream().filter(item -> item.getUser().getUserId() == user.getUserId()).toList();
    }
    public List<TransactionRecord> getAllTransactions() { return List.copyOf(transactions); }
    public List<TransactionRecord> getReturnedHistory() {
        return transactions.stream().filter(item -> item.getStatus().equals("Returned")).toList();
    }
    public List<TransactionRecord> getPendingReturns() {
        return transactions.stream().filter(item -> item.getStatus().equals("Pending Inspection")).toList();
    }

    public synchronized String requestReturn(LibraryUser user, int transactionId) {
        TransactionRecord record = transactions.stream()
            .filter(item -> item.getTransactionId() == transactionId)
            .filter(item -> item.getUser().getUserId() == user.getUserId())
            .filter(item -> item.getStatus().equals("Borrowed"))
            .findFirst().orElse(null);
        if (record == null) return "Active borrowing not found.";
        record.requestReturn();
        return "Return request sent. Please wait for librarian inspection.";
    }

    public synchronized String inspect(int transactionId, boolean damaged) {
        TransactionRecord record = transactions.stream()
            .filter(item -> item.getTransactionId() == transactionId)
            .filter(item -> item.getStatus().equals("Pending Inspection"))
            .findFirst().orElse(null);
        if (record == null) return "Pending return not found.";
        record.inspect(damaged);
        return damaged ? "Return completed. Book marked as damaged." : "Return completed. Copy is available again.";
    }

    public synchronized String payFee(LibraryUser user, int transactionId) {
        TransactionRecord record = transactions.stream()
            .filter(item -> item.getTransactionId() == transactionId)
            .filter(item -> item.getUser().getUserId() == user.getUserId())
            .filter(item -> item.getStatus().equals("Returned"))
            .findFirst().orElse(null);
        if (record == null) return "Returned transaction not found.";
        if (!record.isPaymentRequired()) return "No payment is required.";
        if (record.isPaid()) return "This fee is already paid.";
        record.markPaid();
        return "Payment recorded: ₱" + String.format(Locale.US, "%.0f", record.getPaidAmount()) + ".";
    }

    public synchronized String addBook(String title, String author, String category, int copies) {
        if (blank(title) || blank(author) || blank(category) || copies < 1) {
            return "Enter valid book details and at least one copy.";
        }
        books.add(new Book(bookIds.getAndIncrement(), title, author, category, copies));
        return "Book added.";
    }

    public synchronized String addCopies(int bookId, int copies) {
        Book book = findBook(bookId);
        if (book == null || copies < 1) return "Invalid book or copy quantity.";
        book.addCopies(copies);
        return "Copies added.";
    }

    public long countBorrowed(LibraryUser user) {
        return getHistory(user).stream().filter(item -> item.getStatus().equals("Borrowed")
            || item.getStatus().equals("Pending Inspection")).count();
    }
    public long countReturned(LibraryUser user) {
        return getHistory(user).stream().filter(item -> item.getStatus().equals("Returned")).count();
    }
    public long totalCopies() { return books.stream().mapToLong(Book::getTotalCopies).sum(); }
    public long availableCopies() { return books.stream().mapToLong(Book::getAvailableCopies).sum(); }
    public long borrowedCopies() { return books.stream().mapToLong(Book::getBorrowedCopies).sum(); }
    private boolean blank(String value) { return value == null || value.isBlank(); }
}
