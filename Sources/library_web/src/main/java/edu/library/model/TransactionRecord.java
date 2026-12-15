package edu.library.model;

import java.time.LocalDate;

public class TransactionRecord {
    private final int transactionId;
    private final LibraryUser user;
    private final Book book;
    private final LocalDate borrowedOn;
    private final LocalDate dueDate;
    private String status;
    private String condition;
    private LocalDate returnedOn;
    private double penalty;

    public TransactionRecord(int id, LibraryUser user, Book book) {
        this(id, user, book, LocalDate.now(), LocalDate.now().plusDays(7), null, "Borrowed", "Not checked", 0);
    }

    public TransactionRecord(int id, LibraryUser user, Book book, LocalDate borrowedOn, LocalDate dueDate,
                             LocalDate returnedOn, String status, String condition, double penalty) {
        this.transactionId = id;
        this.user = user;
        this.book = book;
        this.borrowedOn = borrowedOn;
        this.dueDate = dueDate;
        this.returnedOn = returnedOn;
        this.status = status;
        this.condition = condition;
        this.penalty = penalty;
    }

    public int getTransactionId() { return transactionId; }
    public LibraryUser getUser() { return user; }
    public Book getBook() { return book; }
    public LocalDate getBorrowedOn() { return borrowedOn; }
    public LocalDate getDueDate() { return dueDate; }
    public String getStatus() { return status; }
    public String getCondition() { return condition; }
    public LocalDate getReturnedOn() { return returnedOn; }
    public double getPenalty() { return penalty; }
    public void requestReturn() {
        status = "Pending Inspection";
        returnedOn = LocalDate.now();
        long late = Math.max(0, java.time.temporal.ChronoUnit.DAYS.between(dueDate, returnedOn));
        penalty = late * 20.0;
    }
    public void inspect(boolean damaged) {
        condition = damaged ? "Damaged" : "Good";
        status = "Returned";
        book.returnCopy(damaged);
    }
}
