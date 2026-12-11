package library;

public class ReturnBook {
    public String returnBook(Book book, int daysLate, Penalty penalty) {
        if (book == null || penalty == null) return "Invalid book or penalty.";
        if (book.isAvailable()) return "This book has not been borrowed.";
        if (daysLate < 0) return "Invalid number of overdue days.";
        book.updateStatus("Available");
        double fine = penalty.calculate(daysLate);
        penalty.calculatePenalty(fine);
        return "Book successfully returned: " + book.getTitle() + "\nPenalty: PHP " + fine;
    }
}
