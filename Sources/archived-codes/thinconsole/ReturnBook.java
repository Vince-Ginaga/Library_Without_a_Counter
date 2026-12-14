
public class ReturnBook {

    public String returnBook(
            Book book, int daysLate, Penalty penalty) {

        if (book.isAvailable()) {
            return "This book has not been borrowed.";
        }

        if (daysLate < 0) {
            return "Invalid number of overdue days.";
        }

        book.setAvailable(true);

        double fine = penalty.calculate(daysLate);

        return "Book successfully returned: "
                + book.getTitle()
                + "\nPenalty: PHP " + fine;
    }
}