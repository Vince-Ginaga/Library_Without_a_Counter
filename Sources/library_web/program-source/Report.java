public class Report {

    public static void displayReport(User user) {

        int totalBorrowed = 0;
        int totalReturned = 0;

        System.out.println("\n===== BORROWING REPORT =====");

        for (BorrowBookHistory.Record record :
             BorrowBookHistory.history) {

            if (record.user.getUserId() == user.getUserId()) {

                if (record.status.equals("Borrowed")) {
                    totalBorrowed++;
                } else if (record.status.equals("Returned")) {
                    totalReturned++;
                }
            }
        }

        System.out.println("User: " + user.getName());
        System.out.println("Currently Borrowed: " + totalBorrowed);
        System.out.println("Total Returned: " + totalReturned);
        System.out.println("Total Transactions: " +
                           (totalBorrowed + totalReturned));
    }
}