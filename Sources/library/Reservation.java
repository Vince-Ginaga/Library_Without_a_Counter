package library;

import java.time.LocalDate;

public class Reservation {
    private int reservationID;
    private LocalDate reservationDate, expirationDate;
    private String status;
    private Book book;
    private User user;
    public Reservation(int reservationID, LocalDate reservationDate, LocalDate expirationDate) {
        if (reservationID <= 0) throw new IllegalArgumentException("Invalid reservation ID.");
        validateDates(reservationDate, expirationDate);
        this.reservationID=reservationID; this.reservationDate=reservationDate;
        this.expirationDate=expirationDate; this.status="Active";
    }
    public Reservation(int reservationID, LocalDate reservationDate, LocalDate expirationDate, User user, Book book) {
        this(reservationID, reservationDate, expirationDate); this.user=user; this.book=book;
    }
    private void validateDates(LocalDate date, LocalDate expiration) {
        if (date == null || expiration == null) throw new IllegalArgumentException("Dates cannot be empty.");
        if (expiration.isBefore(date)) throw new IllegalArgumentException("Expiration cannot be before reservation date.");
    }
    public void createReservation(LocalDate date, LocalDate expiration) {
        validateDates(date, expiration); reservationDate=date; expirationDate=expiration; status="Active";
    }
    public void cancelReservation() {
        if (!"Active".equals(status)) throw new IllegalArgumentException("Reservation is not active.");
        status="Cancelled";
    }
    public void checkReservationStatus() {
        if ("Active".equals(status) && LocalDate.now().isAfter(expirationDate)) status="Expired";
    }
    public int getReservationID() { return reservationID; }
    public LocalDate getReservationDate() { return reservationDate; }
    public LocalDate getExpirationDate() { return expirationDate; }
    public String getStatus() { checkReservationStatus(); return status; }
    public Book getBook() { return book; }
    public User getUser() { return user; }
}
