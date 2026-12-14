public class Book {

    private int bookId;
    private String title;
    private String genre;
    private boolean available;
    private String reservedBy;

    public Book(int bookId, String title, String genre) {
        this.bookId = bookId;
        this.title = title;
        this.genre = genre;
        this.available = true;
        this.reservedBy = "";
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getReservedBy() {
        return reservedBy;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setReservedBy(String reservedBy) {
        this.reservedBy = reservedBy;
    }
}