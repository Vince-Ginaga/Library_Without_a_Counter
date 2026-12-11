package library;

public class BorrowBook {
    public String borrow(User user, Book book) {
        if (user == null || book == null) return "Invalid user or book.";
        if (!book.isAvailable()) return "Book is not available.";
        book.updateStatus("Borrowed");
        return user.getName() + " successfully borrowed " + book.getTitle();
    }
}
