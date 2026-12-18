public class User {

    private final int userId;
    private final String name;
    private final String username;
    private final String password;

    public User(int userId, String name,
                String username, String password) {
        this.userId = userId;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public boolean passwordMatches(String candidate) {
        return password.equals(candidate);
    }

    // METHODS THAT SUBCLASSES OVERRIDE
    public String getRole() {
        return "USER";
    }

    public int getBorrowLimit() {
        return 0;
    }

    public int getLoanDays() {
        return 0;
    }

    public double getOverdueFeePerDay() {
        return 0;
    }

    public void displayPrivileges() {
        System.out.println("General library user");
    }
}
