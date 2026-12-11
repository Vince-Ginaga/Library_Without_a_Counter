
public class Book {

    private int bookId;
    private String title;
    private boolean available;
    private boolean reserved;
    private int reservedBy;

    public Book(int bookId, String title) {

        this.bookId = bookId;
        this.title = title;
        this.available = true;
        this.reserved = false;
        this.reservedBy = -1;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isReserved() {
        return reserved;
    }

    public int getReservedBy() {
        return reservedBy;
    }

    public void setReservation(int userId) {
        reserved = true;
        reservedBy = userId;
    }

    public void clearReservation() {
        reserved = false;
        reservedBy = -1;
    }
}