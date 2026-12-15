package edu.library.model;

import java.time.LocalDate;

public class TransactionRecord {
    private final int transactionId;
    private final LibraryUser user;
    private final Book book;
    private final LocalDate borrowedOn;
    private final LocalDate dueDate;
    private String status = "Borrowed";
    private String condition = "Not checked";
    private LocalDate returnedOn;
    private double overdueFee;
    private double damageFee;
    private boolean paid;
    private LocalDate paidOn;

    public TransactionRecord(int id, LibraryUser user, Book book) {
        if (id < 1 || user == null || book == null) throw new IllegalArgumentException("Invalid transaction.");
        this.transactionId = id;
        this.user = user;
        this.book = book;
        this.borrowedOn = LocalDate.now();
        this.dueDate = borrowedOn.plusDays(7);
    }

    public TransactionRecord(int id, LibraryUser user, Book book, LocalDate borrowedOn,
                             LocalDate dueDate, LocalDate returnedOn, String status,
                             String condition, double overdueFee, double damageFee,
                             boolean paid, LocalDate paidOn) {
        if (id < 1 || user == null || book == null) throw new IllegalArgumentException("Invalid transaction.");
        this.transactionId = id;
        this.user = user;
        this.book = book;
        this.borrowedOn = borrowedOn == null ? LocalDate.now() : borrowedOn;
        this.dueDate = dueDate == null ? this.borrowedOn.plusDays(7) : dueDate;
        this.returnedOn = returnedOn;
        this.status = status == null ? "Borrowed" : status;
        this.condition = condition == null ? "Not checked" : condition;
        this.overdueFee = overdueFee;
        this.damageFee = damageFee;
        this.paid = paid;
        this.paidOn = paidOn;
    }

    public LocalDate getPaidOn() { return paidOn; }

    public int getTransactionId() { return transactionId; }
    public LibraryUser getUser() { return user; }
    public Book getBook() { return book; }
    public LocalDate getBorrowedOn() { return borrowedOn; }
    public LocalDate getDueDate() { return dueDate; }
    public String getStatus() { return status; }
    public String getCondition() { return condition; }
    public LocalDate getReturnedOn() { return returnedOn; }
    public double getOverdueFee() { return overdueFee; }
    public double getDamageFee() { return damageFee; }
    public double getTotalFee() { return overdueFee + damageFee; }
    public boolean isPaid() { return paid; }
    public double getPaidAmount() { return paid ? getTotalFee() : 0; }
    public double getAmountDue() { return paid ? 0 : getTotalFee(); }
    public boolean isPaymentRequired() { return getTotalFee() > 0; }

    public void requestReturn() {
        if (!"Borrowed".equals(status)) throw new IllegalStateException("This book is not awaiting return.");
        returnedOn = LocalDate.now();
        overdueFee = returnedOn.isAfter(dueDate) ? 20.0 : 0.0;
        status = "Pending Inspection";
    }

    public void inspect(boolean damaged) {
        if (!"Pending Inspection".equals(status)) throw new IllegalStateException("Return is not pending inspection.");
        condition = damaged ? "Damaged" : "Good";
        damageFee = damaged ? 50.0 : 0.0;
        book.returnCopy(damaged);
        status = "Returned";
    }

    public void markPaid() {
        if (!"Returned".equals(status) || !isPaymentRequired()) {
            throw new IllegalStateException("No payable fee exists for this transaction.");
        }
        paid = true;
        paidOn = LocalDate.now();
    }
}
