package edu.library.features;

import edu.library.model.Book;
import edu.library.model.LibraryUser;

/** Borrowing policy checks used before a transaction is created. */
public class BorrowBook {
    public static final int MAX_ACTIVE_BOOKS = 3;
    public static final int LOAN_DAYS = 7;
    public String validateRequest(LibraryUser user, Book book, long activeCount, boolean sameTitleActive) {
        if (user == null) return "Please sign in first.";
        if (user.isLibrarian()) return "Librarian accounts cannot borrow books.";
        if (book == null) return "Book not found.";
        if (sameTitleActive) return "You already have this book borrowed or awaiting inspection.";
        if (activeCount >= MAX_ACTIVE_BOOKS) return "You have reached the 3-book borrowing limit.";
        if (!book.isAvailable()) return "No copies are available. Reserve this book instead.";
        return "VALID";
    }
    public boolean isActiveStatus(String status) {
        return "Borrowed".equals(status) || "Pending Inspection".equals(status);
    }
    public boolean canBorrowMore(long activeCount) { return activeCount < MAX_ACTIVE_BOOKS; }
    public int dueDayCount() { return LOAN_DAYS; }
    public String borrowingConfirmation(String title) {
        return "Borrowing successful: " + (title == null ? "book" : title) + ".";
    }
    public String ticketCode(int transactionId) {
        return String.format("TX-%06d", transactionId);
    }
    public boolean validTransactionId(int id) { return id > 0; }
    public String noCopyMessage() { return "No copies are currently available. You may reserve this book."; }
    public String limitMessage() { return "You have reached the 3-book borrowing limit."; }
    public String duplicateMessage() { return "You already have this book borrowed or awaiting return inspection."; }

    public boolean isWithinLimit(long activeCount) {
        return activeCount >= 0 && activeCount < MAX_ACTIVE_BOOKS;
    }
    public String loanPeriodLabel() { return LOAN_DAYS + " days"; }
    public String borrowerLimitLabel() { return MAX_ACTIVE_BOOKS + " active books maximum"; }
    public boolean isStudentRequest(String role) {
        return role != null && role.equalsIgnoreCase("STUDENT");
    }
    public boolean hasBookReference(Book book) { return book != null && book.getBookId() > 0; }
}
