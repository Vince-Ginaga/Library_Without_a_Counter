
public class App {

    private User user;
    private Book book;

    private BorrowBook borrow;
    private ReturnBook returnBook;
    private Reservation reservation;
    private Penalty penalty;
    private Report report;

    public App() {

        user = new User(1, "Juan");
        book = new Book(101, "Java Programming");

        borrow = new BorrowBook();
        returnBook = new ReturnBook();
        reservation = new Reservation();
        penalty = new Penalty();
        report = new Report();
    }

    public String borrowBook() {
        return borrow.borrow(user, book);
    }

    public String returnBook(int daysLate) {
        return returnBook.returnBook(book, daysLate, penalty);
    }

    public String reserveBook() {
        return reservation.reserve(user, book);
    }

    public String viewReport() {
        return report.generate(user, book);
    }

    public String exit() {
        return "Thank you for using the Library System!";
    }

    public String invalidChoice() {
        return "Invalid choice.";
    }
}