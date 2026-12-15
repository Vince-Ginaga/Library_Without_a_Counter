package edu.library.features;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Startup information shared by the library application. */
public final class App {
    private App() { }
    public static String startupMessage() {
        return "Library Without a Counter is ready.";
    }
    public static String startupMessage(String applicationName) {
        if (applicationName == null || applicationName.isBlank()) {
            return startupMessage();
        }
        return applicationName.trim() + " is ready.";
    }
    public static String currentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }
    public static boolean isStudentRole(String role) {
        return role != null && role.trim().equalsIgnoreCase("STUDENT");
    }
    public static boolean isLibrarianRole(String role) {
        return role != null && role.trim().equalsIgnoreCase("LIBRARIAN");
    }
    public static boolean isSupportedRole(String role) {
        if (role == null) return false;
        return role.equalsIgnoreCase("STUDENT") || role.equalsIgnoreCase("LIBRARIAN");
    }
    public static String normalizeRole(String role) {
        if (!isSupportedRole(role)) throw new IllegalArgumentException("Unsupported account role.");
        return role.trim().toUpperCase();
    }
    public static String normalizeIdentifier(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("ID is required.");
        return value.trim();
    }
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }
    public static String passwordMessage() {
        return "Password must contain at least six characters.";
    }
    public static int defaultLoanDays() { return 7; }
    public static int maximumBorrowedBooks() { return 3; }
    public static double overdueCharge() { return 20.0; }
    public static double damagedBookCharge() { return 50.0; }
}
