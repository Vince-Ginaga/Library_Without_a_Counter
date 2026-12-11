package library;

import java.time.LocalDate;

public class Borrowing {
    private int borrowingID;
    private LocalDate borrowingDate, dueDate, returnDate;
    private String status;
    private Book book;
    public Borrowing(int borrowingID, LocalDate borrowingDate, LocalDate dueDate) {
        this(borrowingID, borrowingDate, dueDate, null);
    }
    public Borrowing(int borrowingID, LocalDate borrowingDate, LocalDate dueDate, Book book) {
        if (borrowingID <= 0) throw new IllegalArgumentException("Invalid borrowing ID.");
        validateDates(borrowingDate, dueDate);
        this.borrowingID = borrowingID; this.borrowingDate = borrowingDate;
        this.dueDate = dueDate; this.book = book; this.status = "Borrowed";
    }
    private void validateDates(LocalDate start, LocalDate due) {
        if (start == null || due == null) throw new IllegalArgumentException("Dates cannot be empty.");
        if (due.isBefore(start)) throw new IllegalArgumentException("Due date cannot be before borrowing date.");
    }
    public void createBorrowing(LocalDate start, LocalDate due) {
        validateDates(start, due); borrowingDate=start; dueDate=due; returnDate=null; status="Borrowed";
    }
    public void processReturn(LocalDate date) {
        if (!"Borrowed".equals(status)) throw new IllegalArgumentException("Book is not currently borrowed.");
        if (date == null || date.isBefore(borrowingDate)) throw new IllegalArgumentException("Invalid return date.");
        returnDate=date; status="Returned";
    }
    public boolean calculateOverdue() {
        LocalDate date = returnDate == null ? LocalDate.now() : returnDate;
        return date.isAfter(dueDate);
    }
    public void checkDueDate() {
        if (dueDate == null) throw new IllegalStateException("Due date is not set.");
        System.out.println("Due date: " + dueDate);
    }
    public int getBorrowingID() { return borrowingID; }
    public LocalDate getBorrowingDate() { return borrowingDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() { return status; }
    public Book getBook() { return book; }
}
