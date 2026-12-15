package edu.library.model;

import java.time.LocalDate;

public class ReservationRecord {
    private final int reservationId;
    private final LibraryUser user;
    private final Book book;
    private final LocalDate requestedOn;
    private String status;

    public ReservationRecord(int id, LibraryUser user, Book book) {
        if (id < 1 || user == null || book == null) throw new IllegalArgumentException("Invalid reservation.");
        this.reservationId = id;
        this.user = user;
        this.book = book;
        this.requestedOn = LocalDate.now();
        this.status = "Waiting";
    }

    public ReservationRecord(int id, LibraryUser user, Book book, LocalDate requestedOn, String status) {
        if (id < 1 || user == null || book == null) throw new IllegalArgumentException("Invalid reservation.");
        this.reservationId = id;
        this.user = user;
        this.book = book;
        this.requestedOn = requestedOn == null ? LocalDate.now() : requestedOn;
        setStatus(status);
    }

    public int getReservationId() { return reservationId; }
    public LibraryUser getUser() { return user; }
    public Book getBook() { return book; }
    public LocalDate getRequestedOn() { return requestedOn; }
    public String getStatus() { return status; }

    public void setStatus(String nextStatus) {
        if (nextStatus == null || nextStatus.isBlank()) {
            throw new IllegalArgumentException("Reservation status is required.");
        }
        String normalized = nextStatus.trim();
        if (!normalized.equals("Waiting") && !normalized.equals("Fulfilled")
                && !normalized.equals("Cancelled")) {
            throw new IllegalArgumentException("Unsupported reservation status.");
        }
        status = normalized;
    }

    public boolean isWaiting() {
        return "Waiting".equals(status);
    }
}
