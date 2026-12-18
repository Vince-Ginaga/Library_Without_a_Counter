import java.time.*;
import java.util.Scanner;

public class ReturnBook {

    public static void returnBook(User user, Scanner sc) {

        System.out.println("\n===== RETURN BOOK =====");
        System.out.print("Enter Book ID to return: ");

        int bookId = App.getChoice(sc);
        Book book = App.findBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        BorrowBookHistory.Record record =
                BorrowBookHistory.active(user, book);

        if (record == null) {
            System.out.println("You have no active loan for this book.");
            return;
        }

        // CHECK BOOK DAMAGE
        boolean damaged;

        while (true) {
            System.out.print("Is the book damaged? (yes/no): ");
            String answer = sc.nextLine().trim();

            if (answer.equalsIgnoreCase("yes")) {
                damaged = true;
                break;
            } else if (answer.equalsIgnoreCase("no")) {
                damaged = false;
                break;
            } else {
                System.out.println("Please enter yes or no.");
            }
        }

        // CALCULATE DAYS LATE
        LocalDate returnDate = LocalDate.now();

        long daysLate = Duration.between(
                record.dueDate.atStartOfDay(),
                returnDate.atStartOfDay()
        ).toDays();

        // CALCULATE TOTAL PENALTY
        record.penalty =
                Penalty.calculateTotalPenalty(user, daysLate, damaged);

        // UPDATE BORROWING RECORD
        record.returnedOn = returnDate;
        record.status = "Returned";
        record.damaged = damaged;

        // Damaged books remain unavailable until inspected.
        book.setAvailable(!damaged);

        System.out.println("\nBook returned successfully!");
        System.out.println("Book: " + book.getTitle());
        System.out.println("Borrower: " + user.getName());

        // DISPLAY PENALTY
        Penalty.displayPenalty(user, daysLate, damaged);

        if (!book.getReservedBy().isEmpty()) {
            System.out.println("Reserved for: " + book.getReservedBy());
        }
    }
}
