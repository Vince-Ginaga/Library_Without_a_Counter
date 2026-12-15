package edu.library.features;

import edu.library.model.Book;
import edu.library.model.LibraryUser;
import edu.library.model.TransactionRecord;
import java.util.List;
import java.util.stream.Collectors;

/** Librarian/administrator operations described in the class diagram. */
public class Administrator {
    private final LibraryUser account;

    public Administrator(LibraryUser account) {
        if (account == null || !account.isLibrarian()) {
            throw new IllegalArgumentException("A librarian account is required.");
        }
        this.account = account;
    }

    public LibraryUser getAccount() { return account; }
    public int getAdminId() { return account.getUserId(); }
    public String getName() { return account.getName(); }

    public void addBook(List<Book> books, Book book) {
        if (books == null || book == null) throw new IllegalArgumentException("Book list and book are required.");
        if (books.stream().anyMatch(existing -> existing.getBookId() == book.getBookId())) {
            throw new IllegalArgumentException("A book with this ID already exists.");
        }
        books.add(book);
    }

    public boolean removeBook(List<Book> books, int bookId) {
        return books.removeIf(book -> book.getBookId() == bookId);
    }

    public List<TransactionRecord> pendingReturns(List<TransactionRecord> records) {
        return records.stream()
                .filter(record -> "Pending Inspection".equals(record.getStatus()))
                .collect(Collectors.toList());
    }

    public List<TransactionRecord> returnedHistory(List<TransactionRecord> records) {
        return records.stream()
                .filter(record -> "Returned".equals(record.getStatus()))
                .collect(Collectors.toList());
    }

    public int totalBookCopies(List<Book> books) {
        return books.stream().mapToInt(Book::getTotalCopies).sum();
    }

    public int availableBookCopies(List<Book> books) {
        return books.stream().mapToInt(Book::getAvailableCopies).sum();
    }

    public String dashboardLabel() { return "Administrator Dashboard"; }
}
