public class Librarian extends User {

    public Librarian(int id, String name,
                     String username, String password) {
        super(id, name, username, password);
    }

    @Override
    public String getRole() {
        return "LIBRARIAN";
    }

    @Override
    public int getBorrowLimit() {
        return 5;
    }

    @Override
    public int getLoanDays() {
        return 14;
    }

    @Override
    public double getOverdueFeePerDay() {
        return 10.00;
    }

    @Override
    public void displayPrivileges() {
        System.out.println("\n===== LIBRARIAN PRIVILEGES =====");
        System.out.println("Role: " + getRole());
        System.out.println("Borrow Limit: " + getBorrowLimit() + " books");
        System.out.println("Loan Duration: " + getLoanDays() + " days");
        System.out.println("Overdue Fee: PHP "
                + getOverdueFeePerDay() + " per day");
    }
}
