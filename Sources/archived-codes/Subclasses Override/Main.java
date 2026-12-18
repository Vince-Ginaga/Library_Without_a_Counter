import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize the 50 books.
        App.initializeBooks();

        // Initialize a librarian for demonstration.
        Register.initializeDemoLibrarian();

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = App.getChoice(sc);

            switch (choice) {
                case 1:
                    User user = Login.login(sc);
                    if (user != null) {
                        App.libraryMenu(user, sc);
                    }
                    break;

                case 2:
                    Register.register(sc);
                    break;

                case 3:
                    System.out.println(
                            "Thank you for using the system!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
