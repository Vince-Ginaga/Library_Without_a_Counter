import java.time.LocalDate;
import java.util.*;

public class BorrowBookHistory {

    public static class Record {

        public final User user;
        public final Book book;

        public final LocalDate borrowedOn;
        public final LocalDate dueDate;

        public LocalDate returnedOn;
        public String status = "Borrowed";
        public double penalty;
        public boolean damaged = false;

        public Record(User user, Book book, LocalDate date) {
            this.user = user;
            this.book = book;
            borrowedOn = date;

            // Uses the overridden loan duration.
            dueDate = date.plusDays(user.getLoanDays());
        }
    }

    private static final ArrayList<Record> records = new ArrayList<>();

    public static List<Record> history() {
        return Collections.unmodifiableList(records);
    }

    public static void add(Record record) {
        records.add(record);
    }

    public static Record active(User user, Book book) {
        for (Record record : records) {
            if (record.user == user &&
                record.book == book &&
                record.status.equals("Borrowed")) {
                return record;
            }
        }
        return null;
    }

    public static int activeCount(User user) {
        int count = 0;

        for (Record record : records) {
            if (record.user == user &&
                record.status.equals("Borrowed")) {
                count++;
            }
        }
        return count;
    }

    public static void displayHistory(User user) {
        System.out.println("\n===== BORROWING HISTORY =====");
        boolean found = false;

        for (Record record : records) {
            if (record.user == user) {
                found = true;

                System.out.println(
                        record.book.getTitle()
                        + " | " + record.status
                        + " | Due: " + record.dueDate
                );

                if (record.returnedOn != null) {
                    System.out.println(
                            "Returned: " + record.returnedOn
                            + " | Penalty: PHP " + record.penalty
                    );
                }
            }
        }

        if (!found) {
            System.out.println("No borrowing records.");
        }
    }
}
