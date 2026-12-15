package edu.library.model;

public class LibraryUser {
    private final int userId;
    private final String name;
    private final String username;
    private final String password;
    private final String role;

    public LibraryUser(int id, String name, String username, String password, String role) {
        if (id < 1) throw new IllegalArgumentException("Invalid user ID.");
        this.userId = id;
        this.name = required(name, "Name");
        this.username = required(username, "User ID");
        this.password = required(password, "Password");
        this.role = normalizeRole(role);
    }

    private String required(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " is required.");
        return value.trim();
    }

    private String normalizeRole(String value) {
        String result = required(value, "Role").toUpperCase();
        if (!result.equals("STUDENT") && !result.equals("LIBRARIAN")) {
            throw new IllegalArgumentException("Role must be STUDENT or LIBRARIAN.");
        }
        return result;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
    public String getStoredPassword() { return password; }
    public boolean isLibrarian() { return "LIBRARIAN".equals(role); }

    public boolean passwordMatches(String value) {
        return value != null && (password.startsWith("pbkdf2$")
                ? edu.library.security.Passwords.matches(value, password) : password.equals(value));
    }
}
