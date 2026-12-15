package edu.library.service;

import edu.library.model.Book;
import edu.library.model.LibraryUser;
import edu.library.model.ReservationRecord;
import edu.library.model.TransactionRecord;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import edu.library.security.Passwords;
import java.nio.file.Path;
import java.time.LocalDate;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;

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
    private final Path dataDirectory;

    public LibraryService(@Value("${library.data-directory:./resources/data}") String dataDirectory) {
        this.dataDirectory = Path.of(dataDirectory).toAbsolutePath().normalize();
        loadData();
        if (books.isEmpty()) {
            seedBooks();
            saveBooks();
        }
    }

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
        users.add(new LibraryUser(userIds.getAndIncrement(), name.trim(), id.trim(), Passwords.hash(password), role));
        saveUsers();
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
        saveBooks();
        saveTransactions();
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
        saveReservations();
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
        saveTransactions();
        return "Return request sent. Please wait for librarian inspection.";
    }

    public synchronized String inspect(int transactionId, boolean damaged) {
        TransactionRecord record = transactions.stream()
            .filter(item -> item.getTransactionId() == transactionId)
            .filter(item -> item.getStatus().equals("Pending Inspection"))
            .findFirst().orElse(null);
        if (record == null) return "Pending return not found.";
        record.inspect(damaged);
        saveBooks();
        saveTransactions();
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
        saveTransactions();
        return "Payment recorded: ₱" + String.format(Locale.US, "%.0f", record.getPaidAmount()) + ".";
    }

    public synchronized String addBook(String title, String author, String category, int copies) {
        if (blank(title) || blank(author) || blank(category) || copies < 1) {
            return "Enter valid book details and at least one copy.";
        }
        books.add(new Book(bookIds.getAndIncrement(), title, author, category, copies));
        saveBooks();
        return "Book added.";
    }

    public synchronized String addCopies(int bookId, int copies) {
        Book book = findBook(bookId);
        if (book == null || copies < 1) return "Invalid book or copy quantity.";
        book.addCopies(copies);
        saveBooks();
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
    private Path file(String name) { return dataDirectory.resolve(name); }

    private void loadData() {
        try {
            Map<Integer, LibraryUser> userMap = new HashMap<>();
            for (String[] row : CsvFiles.read(file("users.csv"),
                    "user_id,name,username,password_hash,role")) {
                if (row.length < 5) continue;
                LibraryUser user = new LibraryUser(Integer.parseInt(row[0]), row[1], row[2], row[3], row[4]);
                users.add(user); userMap.put(user.getUserId(), user);
                userIds.set(Math.max(userIds.get(), user.getUserId() + 1));
            }

            Map<Integer, Book> bookMap = new HashMap<>();
            for (String[] row : CsvFiles.read(file("books.csv"),
                    "book_id,title,author,category,date_created,total_copies,available_copies,damaged_copies")) {
                if (row.length < 8) continue;
                Book book = new Book(Integer.parseInt(row[0]), row[1], row[2], row[3],
                        LocalDate.parse(row[4]), Integer.parseInt(row[5]),
                        Integer.parseInt(row[6]), Integer.parseInt(row[7]));
                books.add(book); bookMap.put(book.getBookId(), book);
                bookIds.set(Math.max(bookIds.get(), book.getBookId() + 1));
            }

            for (String[] row : CsvFiles.read(file("transactions.csv"),
                    "transaction_id,user_id,book_id,borrowed_date,due_date,returned_date,status,condition,overdue_fee,damage_fee,total_fee,payment_status,paid_amount,paid_date")) {
                if (row.length < 14) continue;
                LibraryUser user = userMap.get(Integer.parseInt(row[1]));
                Book book = bookMap.get(Integer.parseInt(row[2]));
                if (user == null || book == null) continue;
                LocalDate returned = row[5].isBlank() ? null : LocalDate.parse(row[5]);
                LocalDate paidOn = row[13].isBlank() ? null : LocalDate.parse(row[13]);
                TransactionRecord record = new TransactionRecord(Integer.parseInt(row[0]), user, book,
                        LocalDate.parse(row[3]), LocalDate.parse(row[4]), returned, row[6], row[7],
                        Double.parseDouble(row[8]), Double.parseDouble(row[9]),
                        "Paid".equalsIgnoreCase(row[11]), paidOn);
                transactions.add(record);
                transactionIds.set(Math.max(transactionIds.get(), record.getTransactionId() + 1));
            }

            for (String[] row : CsvFiles.read(file("reservations.csv"),
                    "reservation_id,user_id,book_id,reservation_date,status")) {
                if (row.length < 5) continue;
                LibraryUser user = userMap.get(Integer.parseInt(row[1]));
                Book book = bookMap.get(Integer.parseInt(row[2]));
                if (user == null || book == null) continue;
                ReservationRecord record = new ReservationRecord(Integer.parseInt(row[0]), user, book,
                        LocalDate.parse(row[3]), row[4]);
                reservations.add(record);
                reservationIds.set(Math.max(reservationIds.get(), record.getReservationId() + 1));
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Could not load library CSV data from " + dataDirectory, exception);
        }
    }

    private void saveUsers() {
        List<String[]> rows = users.stream().map(user -> new String[]{
                String.valueOf(user.getUserId()), user.getName(), user.getUsername(),
                user.getStoredPassword(), user.getRole()}).toList();
        writeCsv("users.csv", "user_id,name,username,password_hash,role", rows);
    }

    private void saveBooks() {
        List<String[]> rows = books.stream().map(book -> new String[]{
                String.valueOf(book.getBookId()), book.getTitle(), book.getAuthor(), book.getCategory(),
                book.getDateCreated().toString(), String.valueOf(book.getTotalCopies()),
                String.valueOf(book.getAvailableCopies()), String.valueOf(book.getDamagedCopies())}).toList();
        writeCsv("books.csv", "book_id,title,author,category,date_created,total_copies,available_copies,damaged_copies", rows);
    }

    private void saveTransactions() {
        List<String[]> rows = transactions.stream().map(record -> new String[]{
                String.valueOf(record.getTransactionId()), String.valueOf(record.getUser().getUserId()),
                String.valueOf(record.getBook().getBookId()), record.getBorrowedOn().toString(),
                record.getDueDate().toString(), record.getReturnedOn() == null ? "" : record.getReturnedOn().toString(),
                record.getStatus(), record.getCondition(), String.valueOf(record.getOverdueFee()),
                String.valueOf(record.getDamageFee()), String.valueOf(record.getTotalFee()),
                record.isPaid() ? "Paid" : "Pending", String.valueOf(record.getPaidAmount()),
                record.getPaidOn() == null ? "" : record.getPaidOn().toString()}).toList();
        writeCsv("transactions.csv", "transaction_id,user_id,book_id,borrowed_date,due_date,returned_date,status,condition,overdue_fee,damage_fee,total_fee,payment_status,paid_amount,paid_date", rows);
    }

    private void saveReservations() {
        List<String[]> rows = reservations.stream().map(record -> new String[]{
                String.valueOf(record.getReservationId()), String.valueOf(record.getUser().getUserId()),
                String.valueOf(record.getBook().getBookId()), record.getRequestedOn().toString(),
                record.getStatus()}).toList();
        writeCsv("reservations.csv", "reservation_id,user_id,book_id,reservation_date,status", rows);
    }

    private void writeCsv(String name, String header, List<String[]> rows) {
        try { CsvFiles.write(file(name), header, rows); }
        catch (IOException exception) { throw new IllegalStateException("Could not save " + name, exception); }
    }

    private boolean blank(String value) { return value == null || value.isBlank(); }
}
