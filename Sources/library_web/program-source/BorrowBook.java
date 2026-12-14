public class BorrowBook {

    public static void borrow(User user, Book book) {

        if (!book.isAvailable()) {
            System.out.println("This book is not available.");
            return;
        }

        if (!book.getReservedBy().isEmpty() &&
            !book.getReservedBy().equals(user.getUsername())) {
            System.out.println("This book is reserved by another user.");
            return;
        }

        book.setAvailable(false);
        book.setReservedBy("");

        BorrowBookHistory.addHistory(user, book);

        System.out.println("Book borrowed successfully!");
        System.out.println("Book: " + book.getTitle());
    }
}