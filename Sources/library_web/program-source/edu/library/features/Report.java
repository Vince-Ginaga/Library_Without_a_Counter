package edu.library.features;

import edu.library.model.Book;
import edu.library.model.TransactionRecord;

import java.util.Collection;

/** Summary calculations used by student and librarian reports. */
public class Report {
    public long titleCount(Collection<Book> books) { return books == null ? 0 : books.size(); }
    public long copyCount(Collection<Book> books) {
        return books == null ? 0 : books.stream().mapToLong(Book::getTotalCopies).sum();
    }
    public long availableCount(Collection<Book> books) {
        return books == null ? 0 : books.stream().mapToLong(Book::getAvailableCopies).sum();
    }
    public long borrowedCount(Collection<Book> books) {
        return books == null ? 0 : books.stream().mapToLong(Book::getBorrowedCopies).sum();
    }
    public long damagedCount(Collection<Book> books) {
        return books == null ? 0 : books.stream().mapToLong(Book::getDamagedCopies).sum();
    }
    public long returnedCount(Collection<TransactionRecord> records) {
        if (records == null) return 0;
        return records.stream().filter(item -> item.getStatus().equals("Returned")).count();
    }
    public long pendingInspectionCount(Collection<TransactionRecord> records) {
        if (records == null) return 0;
        return records.stream().filter(item -> item.getStatus().equals("Pending Inspection")).count();
    }
    public double collectedFees(Collection<TransactionRecord> records) {
        if (records == null) return 0;
        return records.stream().filter(TransactionRecord::isPaid)
                .mapToDouble(TransactionRecord::getPaidAmount).sum();
    }
    public double outstandingFees(Collection<TransactionRecord> records) {
        if (records == null) return 0;
        return records.stream().filter(TransactionRecord::isPaymentRequired)
                .filter(item -> !item.isPaid()).mapToDouble(TransactionRecord::getAmountDue).sum();
    }
    public boolean isEmpty(Collection<?> values) { return values == null || values.isEmpty(); }
}
