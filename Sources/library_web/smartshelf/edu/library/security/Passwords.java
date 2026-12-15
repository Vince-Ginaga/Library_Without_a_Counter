package edu.library.security;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

public final class Passwords {
    private Passwords() {}
    public static String hash(String raw) {
        try {
            byte[] salt = new byte[16]; new SecureRandom().nextBytes(salt);
            PBEKeySpec spec = new PBEKeySpec(raw.toCharArray(), salt, 120000, 256);
            byte[] key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return "pbkdf2$120000$" + Base64.getEncoder().encodeToString(salt) + "$" + Base64.getEncoder().encodeToString(key);
        } catch (Exception e) { throw new IllegalStateException("Could not secure password", e); }
    }
    public static boolean matches(String raw, String stored) {
        if (stored == null || !stored.startsWith("pbkdf2$")) return false;
        try {
            String[] parts=stored.split("\\$"); int rounds=Integer.parseInt(parts[1]);
            byte[] salt=Base64.getDecoder().decode(parts[2]); byte[] expected=Base64.getDecoder().decode(parts[3]);
            PBEKeySpec spec=new PBEKeySpec(raw.toCharArray(),salt,rounds,expected.length*8);
            byte[] actual=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return java.security.MessageDigest.isEqual(expected,actual);
        } catch(Exception e) { return false; }
    }
}
