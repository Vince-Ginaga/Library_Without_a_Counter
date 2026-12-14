package edu.library.features;

import edu.library.model.LibraryUser;

import java.util.Collection;

/** Registration rules shared by student and librarian account creation. */
public class Register {
    public String validate(String id, String name, String password, String role) {
        if (id == null || id.isBlank()) return "ID is required.";
        if (name == null || name.isBlank()) return "Full name is required.";
        if (!App.isValidPassword(password)) return App.passwordMessage();
        if (!App.isSupportedRole(role)) return "Select Student or Librarian.";
        return "VALID";
    }
    public boolean idAlreadyUsed(Collection<LibraryUser> users, String id) {
        if (id == null) return false;
        return users.stream().anyMatch(user -> user.getUsername().equalsIgnoreCase(id.trim()));
    }
    public String normalizeName(String name) {
        return name == null ? "" : name.trim().replaceAll("\\s+", " ");
    }
    public String normalizeId(String id) {
        return id == null ? "" : id.trim();
    }
    public String normalizeRole(String role) { return App.normalizeRole(role); }
    public boolean isStudentRegistration(String role) { return App.isStudentRole(role); }
    public boolean isLibrarianRegistration(String role) { return App.isLibrarianRole(role); }
    public String successMessage() { return "Account created. You can now sign in."; }
    public String duplicateIdMessage() { return "This ID is already registered."; }
    public boolean hasRequiredFields(String id, String name, String password) {
        return id != null && !id.isBlank() && name != null && !name.isBlank()
                && password != null && !password.isBlank();
    }
    public String registrationPath() { return "/register"; }

    public String requiredFieldsMessage() { return "Complete every registration field."; }
    public boolean isPasswordLongEnough(String password) { return App.isValidPassword(password); }
    public boolean canCreateAccount(String id, String name, String password, String role) {
        return validate(id, name, password, role).equals("VALID");
    }
    public String accountRoleLabel(String role) {
        return isLibrarianRegistration(role) ? "Librarian" : "Student";
    }
}
