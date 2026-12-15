package edu.library.model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class LibraryUser {
    private final int userId;
    private final String name;
    private final String username;
    private final String passwordHash;
    private final String role;

    public LibraryUser(int id, String name, String username, String password, String role) {
        this(id, name, username, hash(password), role, true);
    }

    private LibraryUser(int id, String name, String username, String passwordHash, String role, boolean storedHash) {
        this.userId = id;
        this.name = name;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public static LibraryUser fromStoredHash(int id, String name, String username, String passwordHash, String role) {
        return new LibraryUser(id, name, username, passwordHash, role, true);
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
    public String getPasswordHash() { return passwordHash; }
    public boolean isLibrarian() { return "LIBRARIAN".equalsIgnoreCase(role); }
    public boolean passwordMatches(String value) { return passwordHash.equals(hash(value)); }

    private static String hash(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(digest.digest((value == null ? "" : value).getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Password hashing is unavailable.", e);
        }
    }
}
