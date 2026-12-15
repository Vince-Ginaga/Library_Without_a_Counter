package edu.library.model;

import java.time.LocalDate;

public class ReservationRecord {
    private final int reservationId;
    private final LibraryUser user;
    private final Book book;
    private final LocalDate requestedOn;
    private String status;

    public ReservationRecord(int reservationId, LibraryUser user, Book book) {
        this(reservationId, user, book, LocalDate.now(), "Waiting");
    }

    public ReservationRecord(int reservationId, LibraryUser user, Book book, LocalDate requestedOn, String status) {
        this.reservationId = reservationId;
        this.user = user;
        this.book = book;
        this.requestedOn = requestedOn;
        this.status = status;
    }

    public int getReservationId() { return reservationId; }
    public LibraryUser getUser() { return user; }
    public Book getBook() { return book; }
    public LocalDate getRequestedOn() { return requestedOn; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
