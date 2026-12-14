import java.util.*;

public class Register {

    public static ArrayList<User> users = new ArrayList<>();
    private static int nextId = 1;

    public static void register(Scanner sc) {

        System.out.println("\n===== REGISTRATION =====");

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        if (findUser(username) != null) {
            System.out.println("Username already exists.");
            return;
        }

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (name.trim().isEmpty() ||
            username.trim().isEmpty() ||
            password.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        User user = new User(nextId++, name, username, password);
        users.add(user);

        System.out.println("Registration successful!");
    }

    public static User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }

        return null;
    }
}