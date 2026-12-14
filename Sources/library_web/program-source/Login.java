package edu.library.features;

import edu.library.model.LibraryUser;

/** Authentication validation and role checks for sign-in requests. */
public class Login {
    public String validateCredentials(String userId, String password, String role) {
        if (userId == null || userId.isBlank()) return "Enter your student or staff ID.";
        if (password == null || password.isBlank()) return "Enter your password.";
        if (!App.isSupportedRole(role)) return "Choose a valid account type.";
        return "VALID";
    }
    public boolean credentialsMatch(LibraryUser user, String password, String role) {
        if (user == null || password == null || role == null) return false;
        return user.getRole().equalsIgnoreCase(role) && user.passwordMatches(password);
    }
    public boolean isStudent(LibraryUser user) {
        return user != null && !user.isLibrarian();
    }
    public boolean isLibrarian(LibraryUser user) {
        return user != null && user.isLibrarian();
    }
    public String dashboardFor(LibraryUser user) {
        if (user == null) return "/login";
        return user.isLibrarian() ? "/dashboard" : "/dashboard";
    }
    public String failedLoginMessage() { return "Incorrect ID, password, or account type."; }
    public String logoutPath() { return "/logout"; }
    public boolean canAccessLibrarianPage(LibraryUser user) { return isLibrarian(user); }
    public boolean canAccessStudentPage(LibraryUser user) { return isStudent(user); }
    public String normalizedId(String id) { return id == null ? "" : id.trim(); }
    public String normalizedRole(String role) { return role == null ? "" : role.trim().toUpperCase(); }

    public boolean hasSessionUser(LibraryUser user) { return user != null; }
    public boolean canOpenCatalogue(LibraryUser user) { return user != null; }
    public boolean canOpenHistory(LibraryUser user) { return isStudent(user); }
    public String sessionAttributeName() { return "user"; }
    public String loginPagePath() { return "/login"; }
    public String registrationPagePath() { return "/register"; }
    public boolean roleSelectionRequired() { return true; }
}
