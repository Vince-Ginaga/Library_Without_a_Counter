package edu.library.features;

import java.util.List;

/** Shared application rules used by the web and console entry points. */
public final class Main {
    private Main() { }
    public static List<String> supportedCategories() {
        return List.of("History", "Science", "Mathematics", "Programming and IT",
                "Communication", "Literature", "Arts and Culture",
                "Business and Economics", "Education", "General Knowledge");
    }
    public static boolean isValidCategory(String category) {
        if (category == null) return false;
        return supportedCategories().stream().anyMatch(item -> item.equalsIgnoreCase(category.trim()));
    }
    public static String cleanSearchTerm(String search) {
        return search == null ? "" : search.trim().toLowerCase();
    }
    public static boolean hasSearchTerm(String search) {
        return search != null && !search.isBlank();
    }
    public static String applicationTitle() {
        return "Library Without a Counter";
    }
    public static String studentDashboardPath() { return "/dashboard"; }
    public static String librarianDashboardPath() { return "/dashboard"; }
    public static String cataloguePath() { return "/books"; }
    public static String historyPath() { return "/history"; }
    public static String loginPath() { return "/login"; }
    public static String registerPath() { return "/register"; }
    public static boolean isStudentRole(String role) {
        return role != null && role.equalsIgnoreCase("STUDENT");
    }
    public static boolean isLibrarianRole(String role) {
        return role != null && role.equalsIgnoreCase("LIBRARIAN");
    }

    public static String borrowPath(int bookId) { return "/books/" + bookId + "/borrow"; }
    public static String reservePath(int bookId) { return "/books/" + bookId + "/reserve"; }
    public static String ticketPath(int transactionId) { return "/ticket/" + transactionId; }
    public static String librarianBookPath() { return "/librarian/books/new"; }
    public static String reportPath() { return "/report"; }
}
