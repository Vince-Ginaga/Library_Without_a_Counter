package library;

public class App {
    private User user;
    private Book book;
    private BorrowBook borrow;
    private ReturnBook returnBookService;
    private Penalty penalty;
    private Report report;
    private Library library;

    public App() {
        user = new Student(1, "STU-001", "Juan", "juan@example.com", "password123");
        book = new Book(101, "Java Programming", "James Gosling", "Programming");
        library = new Library("Library Without a Counter");
        library.addBook(book);
        borrow = new BorrowBook();
        returnBookService = new ReturnBook();
        penalty = new Penalty();
        report = new Report(1, "Book Status", "Initial report");
    }
    public String borrowBook() { return borrow.borrow(user, book); }
    public String returnBook(int daysLate) { return returnBookService.returnBook(book, daysLate, penalty); }
    public String reserveBook() {
        if (book.isReserved()) return "This book is already reserved.";
        if (!book.isAvailable()) return "This book is currently borrowed.";
        book.updateStatus("Reserved");
        return user.getName() + " successfully reserved " + book.getTitle();
    }
    public String viewReport() {
        String content = "===== LIBRARY REPORT ====="
                + "\nLibrary: " + library.getLibraryName()
                + "\nUser ID: " + user.getUserID()
                + "\nUser Name: " + user.getName()
                + "\nBook ID: " + book.getBookID()
                + "\nBook Title: " + book.getTitle()
                + "\nBook Status: " + book.getStatus();
        report.generateReport(content);
        return content;
    }
    public String exit() { return "Thank you for using the Library System!"; }
    public String invalidChoice() { return "Invalid choice."; }
    public User getUser() { return user; }
    public Book getBook() { return book; }
    public Library getLibrary() { return library; }
}
