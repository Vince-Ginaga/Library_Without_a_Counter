import java.util.Scanner;

public class ReturnBook {

    public static void returnBook(User user, Scanner sc) {

        System.out.println("\n===== RETURN BOOK =====");

        System.out.print("Enter Transaction ID: ");
        int id = App.getChoice(sc);

        BorrowBookHistory.Record record =
            BorrowBookHistory.findActiveTransaction(id, user);

        if (record == null) {
            System.out.println("Active transaction not found.");
            return;
        }

        System.out.print("Enter Number of Days Late: ");
        int daysLate = App.getChoice(sc);

        if (daysLate < 0) {
            System.out.println("Invalid number of days.");
            return;
        }

        record.status = "Returned";
        record.book.setAvailable(true);

        System.out.println("Book returned successfully!");

        Penalty.calculatePenalty(daysLate);
    }
}