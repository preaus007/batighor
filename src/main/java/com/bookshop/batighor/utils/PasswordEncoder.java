package com.bookshop.batighor.utils;

import java.security.SecureRandom;

public class PasswordEncoder {
    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    // Generate random string of given length
    private static String randomString(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(CHARS.charAt(RANDOM.nextInt(CHARS.length())));
        }
        return sb.toString();
    }

    // Encode password by adding random chars at start + end
    public static String encode(String password) {
        String prefix = randomString(3);
        String suffix = randomString(3);
        return prefix + password + suffix;
    }

    // Check if encoded password matches (reverse logic)
    public static boolean matches(String rawPassword, String encodedPassword) {
        if (encodedPassword.length() < 6) return false;
        String extracted = encodedPassword.substring(3, encodedPassword.length() - 3);
        return extracted.equals(rawPassword);
    }
}
