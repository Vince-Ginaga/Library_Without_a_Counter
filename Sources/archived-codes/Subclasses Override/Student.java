public class Student extends User {

    public Student(int id, String name,
                   String username, String password) {
        super(id, name, username, password);
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }

    @Override
    public int getBorrowLimit() {
        return 3;
    }

    @Override
    public int getLoanDays() {
        return 7;
    }

    @Override
    public double getOverdueFeePerDay() {
        return 20.00;
    }

    @Override
    public void displayPrivileges() {
        System.out.println("\n===== STUDENT PRIVILEGES =====");
        System.out.println("Role: " + getRole());
        System.out.println("Borrow Limit: " + getBorrowLimit() + " books");
        System.out.println("Loan Duration: " + getLoanDays() + " days");
        System.out.println("Overdue Fee: PHP "
                + getOverdueFeePerDay() + " per day");
    }
}
