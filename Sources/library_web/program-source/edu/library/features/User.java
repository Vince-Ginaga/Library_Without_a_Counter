package edu.library.features;

import edu.library.model.LibraryUser;

/** User role and profile display helpers. */
public class User {
    private final LibraryUser account;

    public User(LibraryUser account) {
        if (account == null) {
            throw new IllegalArgumentException("A user account is required.");
        }
        this.account = account;
    }

    public LibraryUser getAccount() { return account; }
    public int getUserId() { return account.getUserId(); }
    public String getName() { return account.getName(); }
    public String getUsername() { return account.getUsername(); }
    public boolean isValid(LibraryUser user) {
        return user != null && user.getUserId() > 0 && !user.getUsername().isBlank();
    }
    public boolean isStudent(LibraryUser user) {
        return isValid(user) && !user.isLibrarian();
    }
    public boolean isLibrarian(LibraryUser user) {
        return isValid(user) && user.isLibrarian();
    }
    public String displayName(LibraryUser user) {
        return isValid(user) ? user.getName() : "Guest";
    }
    public String displayId(LibraryUser user) {
        return isValid(user) ? user.getUsername() : "—";
    }
    public String roleLabel(LibraryUser user) {
        if (!isValid(user)) return "Guest";
        return user.isLibrarian() ? "Librarian" : "Student";
    }
    public boolean sameAccount(LibraryUser first, LibraryUser second) {
        return isValid(first) && isValid(second) && first.getUserId() == second.getUserId();
    }
    public boolean canManageBooks(LibraryUser user) { return isLibrarian(user); }
    public boolean canBorrowBooks(LibraryUser user) { return isStudent(user); }
    public boolean canInspectReturns(LibraryUser user) { return isLibrarian(user); }
    public boolean canPayFees(LibraryUser user) { return isStudent(user); }

    public String profileSummary(LibraryUser user) {
        if (!isValid(user)) return "No signed-in account";
        return displayName(user) + " (" + displayId(user) + ")";
    }
    public boolean hasStudentPermissions(LibraryUser user) { return isStudent(user); }
    public boolean hasStaffPermissions(LibraryUser user) { return isLibrarian(user); }
    public String accountType(LibraryUser user) { return roleLabel(user); }
    public boolean validIdFormat(String id) { return id != null && !id.isBlank(); }
    public boolean validName(String name) { return name != null && !name.isBlank(); }
}
