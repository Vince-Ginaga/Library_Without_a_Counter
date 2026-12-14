import java.util.*;

public class BorrowBookHistory {

    public static class Record {

        int transactionId;
        User user;
        Book book;
        String status;

        public Record(int transactionId, User user, Book book) {
            this.transactionId = transactionId;
            this.user = user;
            this.book = book;
            this.status = "Borrowed";
        }
    }

    public static ArrayList<Record> history = new ArrayList<>();
    private static int nextTransactionId = 1;

    public static void addHistory(User user, Book book) {
        history.add(new Record(nextTransactionId++, user, book));
    }

    public static void displayHistory(User user) {

        System.out.println("\n===== BORROWED BOOK HISTORY =====");

        boolean found = false;

        for (Record record : history) {

            if (record.user.getUserId() == user.getUserId()) {

                found = true;

                System.out.println("--------------------------------");
                System.out.println("Transaction ID: " + record.transactionId);
                System.out.println("Book ID: " + record.book.getBookId());
                System.out.println("Book Title: " + record.book.getTitle());
                System.out.println("Status: " + record.status);
            }
        }

        if (!found) {
            System.out.println("No borrowing history found.");
        }
    }

    public static Record findActiveTransaction(int id, User user) {

        for (Record record : history) {

            if (record.transactionId == id &&
                record.user.getUserId() == user.getUserId() &&
                record.status.equals("Borrowed")) {

                return record;
            }
        }

        return null;
    }

    public static int getNextTransactionId() {
        return nextTransactionId;
    }
}