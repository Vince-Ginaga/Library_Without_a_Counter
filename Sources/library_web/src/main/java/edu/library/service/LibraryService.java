package edu.library.service;

import edu.library.model.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class LibraryService {
    private final List<Book> books = new ArrayList<>();
    private final List<LibraryUser> users = new ArrayList<>();
    private final List<TransactionRecord> transactions = new ArrayList<>();
    private final List<ReservationRecord> reservations = new ArrayList<>();
    private final CsvStorage csv = new CsvStorage();
    private final AtomicInteger userIds = new AtomicInteger(1);
    private final AtomicInteger transactionIds = new AtomicInteger(1);
    private final AtomicInteger bookIds = new AtomicInteger(1);
    private final AtomicInteger reservationIds = new AtomicInteger(1);

    public LibraryService() {
        loadUsers();
        loadBooks();
        loadTransactions();
        loadReservations();
        if (books.isEmpty()) { seed(); saveBooks(); }
    }

 private void seed(){String[][] data={
 {"The Diary of a Young Girl","Anne Frank","History"},{"Guns, Germs, and Steel","Jared Diamond","History"},{"The Wright Brothers","David McCullough","History"},{"A People's History of the United States","Howard Zinn","History"},{"The Silk Roads","Peter Frankopan","History"},
 {"A Brief History of Time","Stephen Hawking","Science"},{"The Selfish Gene","Richard Dawkins","Science"},{"Cosmos","Carl Sagan","Science"},{"The Gene: An Intimate History","Siddhartha Mukherjee","Science"},{"The Immortal Life of Henrietta Lacks","Rebecca Skloot","Science"},
 {"How to Solve It","George Pólya","Mathematics"},{"The Art of Mathematics","Béla Bollobás","Mathematics"},{"Introduction to Linear Algebra","Gilbert Strang","Mathematics"},{"Calculus","James Stewart","Mathematics"},{"The Joy of x","Steven Strogatz","Mathematics"},
 {"Java: The Complete Reference","Herbert Schildt","Programming and IT"},{"Clean Code","Robert C. Martin","Programming and IT"},{"Python Crash Course","Eric Matthes","Programming and IT"},{"The Pragmatic Programmer","Andrew Hunt and David Thomas","Programming and IT"},{"Computer Networking: A Top-Down Approach","James Kurose and Keith Ross","Programming and IT"},
 {"The Elements of Style","William Strunk Jr. and E. B. White","Communication"},{"On Writing Well","William Zinsser","Communication"},{"Made to Stick","Chip Heath and Dan Heath","Communication"},{"Talk Like TED","Carmine Gallo","Communication"},{"The Art of Public Speaking","Stephen Lucas","Communication"},
 {"Pride and Prejudice","Jane Austen","Literature"},{"To Kill a Mockingbird","Harper Lee","Literature"},{"The Great Gatsby","F. Scott Fitzgerald","Literature"},{"Noli Me Tangere","José Rizal","Literature"},{"The Little Prince","Antoine de Saint-Exupéry","Literature"},
 {"The Story of Art","E. H. Gombrich","Arts and Culture"},{"Ways of Seeing","John Berger","Arts and Culture"},{"The Art Book","Phaidon Editors","Arts and Culture"},{"A World History of Art","Hugh Honour and John Fleming","Arts and Culture"},{"Filipino Heritage","Gilda Cordero-Fernando","Arts and Culture"},
 {"The Lean Startup","Eric Ries","Business and Economics"},{"The Intelligent Investor","Benjamin Graham","Business and Economics"},{"Freakonomics","Steven D. Levitt and Stephen J. Dubner","Business and Economics"},{"Thinking, Fast and Slow","Daniel Kahneman","Business and Economics"},{"The Wealth of Nations","Adam Smith","Business and Economics"},
 {"Pedagogy of the Oppressed","Paulo Freire","Education"},{"How Learning Works","Susan A. Ambrose et al.","Education"},{"The First Days of School","Harry K. Wong and Rosemary T. Wong","Education"},{"Mindset","Carol S. Dweck","Education"},{"The Courage to Teach","Parker J. Palmer","Education"},
 {"The World Almanac","Multiple contributors","General Knowledge"},{"The Book of Why","Judea Pearl and Dana Mackenzie","General Knowledge"},{"Factfulness","Hans Rosling","General Knowledge"},{"The Guinness World Records","Guinness World Records","General Knowledge"},{"The Knowledge Book","National Geographic","General Knowledge"}};
 for(int i=0;i<data.length;i++)books.add(new Book(bookIds.getAndIncrement(),data[i][0],data[i][1],data[i][2],2+(i%2)));}

    private void loadUsers() {
        for (List<String> r : csv.read("users.csv")) {
            if (r.size() < 5) continue;
            LibraryUser user = LibraryUser.fromStoredHash(Integer.parseInt(r.get(0)), r.get(1), r.get(2), r.get(3), r.get(4));
            users.add(user);
            userIds.set(Math.max(userIds.get(), user.getUserId() + 1));
        }
    }

    private void loadBooks() {
        for (List<String> r : csv.read("books.csv")) {
            if (r.size() < 8) continue;
            Book book = new Book(Integer.parseInt(r.get(0)), r.get(1), r.get(2), r.get(3), LocalDate.parse(r.get(4)),
                    Integer.parseInt(r.get(5)), Integer.parseInt(r.get(6)), Integer.parseInt(r.get(7)));
            books.add(book);
            bookIds.set(Math.max(bookIds.get(), book.getBookId() + 1));
        }
    }

    private void loadTransactions() {
        for (List<String> r : csv.read("transactions.csv")) {
            if (r.size() < 9) continue;
            LibraryUser user = findUser(Integer.parseInt(r.get(1)));
            Book book = findBook(Integer.parseInt(r.get(2)));
            if (user == null || book == null) continue;
            LocalDate returned = r.get(5).isBlank() ? null : LocalDate.parse(r.get(5));
            TransactionRecord tx = new TransactionRecord(Integer.parseInt(r.get(0)), user, book,
                    LocalDate.parse(r.get(3)), LocalDate.parse(r.get(4)), returned, r.get(6), r.get(7), Double.parseDouble(r.get(8)));
            transactions.add(tx);
            transactionIds.set(Math.max(transactionIds.get(), tx.getTransactionId() + 1));
        }
    }

    private void loadReservations() {
        for (List<String> r : csv.read("reservations.csv")) {
            if (r.size() < 5) continue;
            LibraryUser user = findUser(Integer.parseInt(r.get(1)));
            Book book = findBook(Integer.parseInt(r.get(2)));
            if (user == null || book == null) continue;
            reservations.add(new ReservationRecord(Integer.parseInt(r.get(0)), user, book, LocalDate.parse(r.get(3)), r.get(4)));
            reservationIds.set(Math.max(reservationIds.get(), Integer.parseInt(r.get(0)) + 1));
        }
    }

    private LibraryUser findUser(int id) { return users.stream().filter(u -> u.getUserId() == id).findFirst().orElse(null); }

    private void saveUsers() {
        List<List<String>> rows = users.stream().map(u -> List.of(String.valueOf(u.getUserId()), u.getName(), u.getUsername(), u.getPasswordHash(), u.getRole())).toList();
        csv.write("users.csv", "user_id,name,username,password_hash,role", rows);
    }

    private void saveBooks() {
        List<List<String>> rows = books.stream().map(b -> List.of(String.valueOf(b.getBookId()), b.getTitle(), b.getAuthor(), b.getCategory(),
                b.getDateCreated().toString(), String.valueOf(b.getTotalCopies()), String.valueOf(b.getAvailableCopies()), String.valueOf(b.getDamagedCopies()))).toList();
        csv.write("books.csv", "book_id,title,author,category,date_created,total_copies,available_copies,damaged_copies", rows);
    }

    private void saveTransactions() {
        List<List<String>> rows = transactions.stream().map(t -> List.of(String.valueOf(t.getTransactionId()), String.valueOf(t.getUser().getUserId()),
                String.valueOf(t.getBook().getBookId()), t.getBorrowedOn().toString(), t.getDueDate().toString(),
                t.getReturnedOn() == null ? "" : t.getReturnedOn().toString(), t.getStatus(), t.getCondition(), String.valueOf(t.getPenalty()),
                "0", String.valueOf(t.getPenalty()), t.getPenalty() > 0 ? "Unpaid" : "N/A", "0", "")).toList();
        csv.write("transactions.csv", "transaction_id,user_id,book_id,borrowed_date,due_date,returned_date,status,condition,overdue_fee,damage_fee,total_fee,payment_status,paid_amount,paid_date", rows);
    }

    private void saveReservations() {
        List<List<String>> rows = reservations.stream().map(r -> List.of(String.valueOf(r.getReservationId()), String.valueOf(r.getUser().getUserId()),
                String.valueOf(r.getBook().getBookId()), r.getRequestedOn().toString(), r.getStatus())).toList();
        csv.write("reservations.csv", "reservation_id,user_id,book_id,reservation_date,status", rows);
    }

    public List<Book> getBooks() { return books; }
    public List<String> getCategories() { return books.stream().map(Book::getCategory).distinct().sorted().toList(); }
    public List<Book> search(String q, String category, String status) {
        return books.stream().filter(b -> q == null || q.isBlank() || b.getTitle().toLowerCase().contains(q.toLowerCase()) || b.getAuthor().toLowerCase().contains(q.toLowerCase()) || b.getCategory().toLowerCase().contains(q.toLowerCase()))
                .filter(b -> category == null || category.isBlank() || b.getCategory().equals(category))
                .filter(b -> status == null || status.isBlank() || b.getStatus().equals(status)).collect(Collectors.toList());
    }
    public Book findBook(int id) { return books.stream().filter(b -> b.getBookId() == id).findFirst().orElse(null); }

    public synchronized String register(String role, String id, String name, String password) {
        if (id == null || id.isBlank() || name == null || name.isBlank() || password == null || password.isBlank()) return "Please complete all fields.";
        if (users.stream().anyMatch(u -> u.getUsername().equalsIgnoreCase(id.trim()))) return "This ID is already registered.";
        users.add(new LibraryUser(userIds.getAndIncrement(), name.trim(), id.trim(), password, role));
        saveUsers();
        return "Account created. You can now sign in.";
    }
    public LibraryUser login(String id, String password, String role) {
        return users.stream().filter(u -> u.getUsername().equalsIgnoreCase(id == null ? "" : id.trim()) && u.passwordMatches(password == null ? "" : password) && u.getRole().equalsIgnoreCase(role)).findFirst().orElse(null);
    }
    public synchronized String borrow(LibraryUser user, int id) {
        Book b = findBook(id);
        if (b == null) return "Book not found.";
        if (!b.isAvailable()) return "No copies are currently available.";
        if (countBorrowed(user) >= 3) return "You have reached the 3-book borrowing limit.";
        if (transactions.stream().anyMatch(t -> t.getUser().getUserId() == user.getUserId() && t.getBook().getBookId() == id && (t.getStatus().equals("Borrowed") || t.getStatus().equals("Pending Inspection")))) return "You already have this book borrowed.";
        b.borrowCopy();
        transactions.add(new TransactionRecord(transactionIds.getAndIncrement(), user, b));
        saveBooks(); saveTransactions();
        return "Borrowing successful.";
    }
    public synchronized String reserve(LibraryUser user, int id) {
        Book book = findBook(id);
        if (book == null) return "Book not found.";
        if (book.isAvailable()) return "A copy is available. You can borrow it instead.";
        if (reservations.stream().anyMatch(r -> r.getUser().getUserId() == user.getUserId() && r.getBook().getBookId() == id && r.getStatus().equals("Waiting"))) return "You already reserved this book.";
        reservations.add(new ReservationRecord(reservationIds.getAndIncrement(), user, book));
        saveReservations();
        return "Reservation saved.";
    }
    public synchronized String requestReturn(LibraryUser user, int tx) {
        TransactionRecord r = transactions.stream().filter(t -> t.getTransactionId() == tx && t.getUser().getUserId() == user.getUserId() && t.getStatus().equals("Borrowed")).findFirst().orElse(null);
        if (r == null) return "Active borrowing not found.";
        r.requestReturn(); saveTransactions();
        return "Return request sent. Please wait for librarian inspection.";
    }
    public synchronized String inspect(int tx, boolean damaged) {
        TransactionRecord r = transactions.stream().filter(t -> t.getTransactionId() == tx && t.getStatus().equals("Pending Inspection")).findFirst().orElse(null);
        if (r == null) return "Pending return not found.";
        r.inspect(damaged); saveBooks(); saveTransactions();
        return damaged ? "Return completed. Book marked as damaged." : "Return completed. Copy is available again.";
    }
    public synchronized String addBook(String title, String author, String category, int copies) {
        if (title == null || title.isBlank() || author == null || author.isBlank() || category == null || category.isBlank() || copies < 1) return "Enter valid book details and at least one copy.";
        books.add(new Book(bookIds.getAndIncrement(), title.trim(), author.trim(), category.trim(), copies)); saveBooks(); return "Book added.";
    }
    public synchronized String addCopies(int id, int copies) {
        Book b = findBook(id); if (b == null || copies < 1) return "Invalid book or copy quantity.";
        b.addCopies(copies); saveBooks(); return "Copies added.";
    }
    public List<TransactionRecord> getHistory(LibraryUser u) { return transactions.stream().filter(t -> t.getUser().getUserId() == u.getUserId()).toList(); }
    public List<TransactionRecord> getAllTransactions() { return transactions; }
    public List<TransactionRecord> getPendingReturns() { return transactions.stream().filter(t -> t.getStatus().equals("Pending Inspection")).toList(); }
    public List<TransactionRecord> getBorrowedTransactions() { return transactions.stream().filter(t -> t.getStatus().equals("Borrowed") || t.getStatus().equals("Pending Inspection")).toList(); }
    public List<ReservationRecord> getReservations(LibraryUser user) { return reservations.stream().filter(r -> r.getUser().getUserId() == user.getUserId()).toList(); }
    public long countBorrowed(LibraryUser u) { return getHistory(u).stream().filter(t -> t.getStatus().equals("Borrowed") || t.getStatus().equals("Pending Inspection")).count(); }
    public long countReturned(LibraryUser u) { return getHistory(u).stream().filter(t -> t.getStatus().equals("Returned")).count(); }
    public long totalCopies() { return books.stream().mapToLong(Book::getTotalCopies).sum(); }
    public long availableCopies() { return books.stream().mapToLong(Book::getAvailableCopies).sum(); }
    public long borrowedCopies() { return books.stream().mapToLong(Book::getBorrowedCopies).sum(); }
}
