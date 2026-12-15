package edu.library.features;

import edu.library.model.Book;
import edu.library.model.LibraryUser;
import edu.library.model.ReservationRecord;

import java.util.Collection;

/** Reservation eligibility, duplicate checks, and queue status helpers. */
public class Reservation {
    public String validate(LibraryUser user, Book book) {
        if (user == null) return "Please sign in first.";
        if (user.isLibrarian()) return "Librarian accounts cannot reserve books.";
        if (book == null) return "Book not found.";
        if (book.isAvailable()) return "A copy is available. Borrow it instead of reserving.";
        return "VALID";
    }
    public boolean alreadyWaiting(Collection<ReservationRecord> records, int userId, int bookId) {
        return records.stream().anyMatch(item -> item.getUser().getUserId() == userId
                && item.getBook().getBookId() == bookId && item.isWaiting());
    }
    public long waitingCount(Collection<ReservationRecord> records, int bookId) {
        return records.stream().filter(item -> item.getBook().getBookId() == bookId)
                .filter(ReservationRecord::isWaiting).count();
    }
    public boolean canReserve(Book book) { return book != null && !book.isAvailable(); }
    public String waitingLabel() { return "Waiting"; }
    public String fulfilledLabel() { return "Fulfilled"; }
    public String cancelledLabel() { return "Cancelled"; }
    public String duplicateMessage() { return "You already reserved this book."; }
    public String savedMessage() { return "Reservation request saved."; }
    public boolean belongsToUser(ReservationRecord record, int userId) {
        return record != null && record.getUser().getUserId() == userId;
    }

    public boolean isActiveReservation(ReservationRecord record) {
        return record != null && record.isWaiting();
    }
    public boolean canCancel(ReservationRecord record) {
        return isActiveReservation(record);
    }
    public String reservationCode(int id) { return String.format("RS-%05d", id); }
    public boolean validReservationId(int id) { return id > 0; }
    public String queueInformation(long position) {
        return position < 1 ? "Queue position unavailable" : "Queue position: " + position;
    }
}
