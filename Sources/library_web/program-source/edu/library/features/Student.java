package edu.library.features;

import edu.library.model.LibraryUser;
import edu.library.model.TransactionRecord;
import edu.library.model.ReservationRecord;
import java.util.List;
import java.util.stream.Collectors;

/** Student-specific operations and visibility rules from the UML diagram. */
public class Student extends User {

    private final LibraryUser studentAccount;

    public Student(LibraryUser account) {
        super();
        this.studentAccount = account;
        if (account.isLibrarian()) {
            throw new IllegalArgumentException("A student account is required.");
        }
    }

    private LibraryUser getAccount() { return studentAccount; }

    public int getStudentId() { return getAccount().getUserId(); }
    public String getStudentCode() { return getAccount().getUsername(); }

    public List<TransactionRecord> viewBorrowingHistory(List<TransactionRecord> records) {
        return records.stream()
                .filter(record -> record.getUser().getUserId() == getAccount().getUserId())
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
                .filter(record -> record.getUser().getUserId() == getAccount().getUserId())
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
