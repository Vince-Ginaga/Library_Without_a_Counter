package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        App app = new App();
        boolean running = true;
        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");
        while (running) {
            System.out.println("\n1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. Reserve Book");
            System.out.println("4. View Report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }
            int choice = scanner.nextInt();
            String result;
            switch (choice) {
                case 1: result = app.borrowBook(); break;
                case 2:
                    System.out.print("Enter days overdue: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Please enter a valid number.");
                        scanner.nextLine();
                        continue;
                    }
                    result = app.returnBook(scanner.nextInt());
                    break;
                case 3: result = app.reserveBook(); break;
                case 4: result = app.viewReport(); break;
                case 0: result = app.exit(); running = false; break;
                default: result = app.invalidChoice();
            }
            System.out.println("\n" + result);
        }
        scanner.close();
    }
}
