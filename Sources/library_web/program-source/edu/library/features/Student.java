package edu.library.features;

import edu.library.model.LibraryUser;
import edu.library.model.TransactionRecord;
import edu.library.model.ReservationRecord;
import java.util.List;
import java.util.stream.Collectors;

/** Student-specific operations and visibility rules from the UML diagram. */
public class Student {
    private final LibraryUser account;

    public Student(LibraryUser account) {
        if (account == null || account.isLibrarian()) {
            throw new IllegalArgumentException("A student account is required.");
        }
        this.account = account;
    }

    public LibraryUser getAccount() { return account; }
    public int getStudentId() { return account.getUserId(); }
    public String getName() { return account.getName(); }
    public String getStudentCode() { return account.getUsername(); }

    public List<TransactionRecord> viewBorrowingHistory(List<TransactionRecord> records) {
        return records.stream()
                .filter(record -> record.getUser().getUserId() == account.getUserId())
                .collect(Collectors.toList());
    }

    public List<TransactionRecord> getActiveBorrowings(List<TransactionRecord> records) {
        return viewBorrowingHistory(records).stream()
                .filter(record -> "Borrowed".equals(record.getStatus())
                        || "Pending Inspection".equals(record.getStatus()))
                .collect(Collectors.toList());
    }

    public List<ReservationRecord> viewReservations(List<ReservationRecord> records) {
        return records.stream()
                .filter(record -> record.getUser().getUserId() == account.getUserId())
                .collect(Collectors.toList());
    }

    public List<TransactionRecord> viewUnpaidPenalties(List<TransactionRecord> records) {
        return viewBorrowingHistory(records).stream()
                .filter(record -> record.getTotalFee() > 0 && !record.isPaid())
                .collect(Collectors.toList());
    }

    public boolean canBorrowMore(List<TransactionRecord> records, int maximum) {
        return getActiveBorrowings(records).size() < maximum;
    }

    public boolean alreadyHasBook(List<TransactionRecord> records, int bookId) {
        return getActiveBorrowings(records).stream()
                .anyMatch(record -> record.getBook().getBookId() == bookId);
    }

    public String dashboardLabel() { return "Student Dashboard"; }
}
