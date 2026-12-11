
public class Reservation {

    public String reserve(User user, Book book) {

        if (book.isReserved()) {
            return "This book is already reserved.";
        }

        book.setReservation(user.getUserId());

        return user.getName()
                + " successfully reserved "
                + book.getTitle();
    }
}