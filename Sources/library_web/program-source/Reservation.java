public class Reservation {

    public static void reserve(User user, Book book) {

        if (book.isAvailable()) {
            System.out.println("This book is currently available.");
            System.out.println("You can borrow it instead of reserving.");
            return;
        }

        if (!book.getReservedBy().isEmpty()) {
            System.out.println("This book already has a reservation.");
            return;
        }

        book.setReservedBy(user.getUsername());

        System.out.println("Book reserved successfully!");
        System.out.println("Reserved Book: " + book.getTitle());
    }
}