package SmallConsole;

public class Menu {

    public static void main(String[] args) {

        System.out.println("===== LIBRARY SYSTEM =====");
        System.out.println("1. User");
        System.out.println("2. Borrow Book");
        System.out.println("3. Return Book");
        System.out.println("4. Penalty");
        System.out.println("5. Report");
        System.out.println("==========================");

        User user = new User();
        user.login();

        Borrow borrowing = new Borrow();
        borrowing.borrowBook();
        borrowing.returnBook();

        Penalty penalty = new Penalty();
        penalty.calculatePenalty();

        Report report = new Report();
        report.generateReport();

        System.out.println("Library flow completed.");
    }
}