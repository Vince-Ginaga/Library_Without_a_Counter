import java.util.Scanner;

public class Login {

    public static User login(Scanner sc) {

        System.out.println("\n===== LOGIN =====");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        User user = Register.findUser(username);

        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Login successful!");
            return user;
        }

        System.out.println("Invalid username or password.");
        return null;
    }
}