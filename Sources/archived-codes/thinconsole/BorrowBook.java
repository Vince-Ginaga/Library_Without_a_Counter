
public class BorrowBook {

    public String borrow(User user, Book book) {

        if (!book.isAvailable()) {
            return "Book is already borrowed.";
        }

        if (book.isReserved()
                && book.getReservedBy() != user.getUserId()) {
            return "Book is reserved by another user.";
        }

        book.setAvailable(false);
        book.clearReservation();

        return user.getName()
                + " successfully borrowed "
                + book.getTitle();
    }
}