import java.util.*;

public class Register {

    public static final ArrayList<User> users = new ArrayList<>();
    private static int nextId = 1;

    // Demo librarian account
    public static void initializeDemoLibrarian() {
        if (findUser("librarian") == null) {
            User librarian = new Librarian(
                    nextId++,
                    "Library Staff",
                    "librarian",
                    "library123"
            );

            users.add(librarian);
        }
    }

    public static void register(Scanner sc) {
        System.out.println("\n===== REGISTRATION =====");

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Username: ");
        String username = sc.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        if (findUser(username) != null) {
            System.out.println("Username already exists.");
            return;
        }

        if (password.length() < 6) {
            System.out.println(
                    "Password must contain at least six characters.");
            return;
        }

        // Student subclass is used here.
        User user = new Student(
                nextId++,
                name,
                username,
                password
        );

        users.add(user);
        System.out.println("Student registration successful!");
    }

    public static User findUser(String username) {
        for (User user : users) {
            if (user.getUsername()
                    .equalsIgnoreCase(username.trim())) {
                return user;
            }
        }
        return null;
    }
}
