package com.ct.util;

import java.util.regex.Pattern;

public final class InputValidator {

    // ---------------- Constants ----------------

    private static final int MIN_PASSWORD_LENGTH = 6;
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    // ---------------- Constructor ----------------

    private InputValidator() {
        // utility class → no instances
    }

    // ---------------- String validation ----------------

    public static void notBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    public static void maxLength(String value, int max, String fieldName) {
        if (value != null && value.length() > max) {
            throw new IllegalArgumentException(
                    fieldName + " must be at most " + max + " characters"
            );
        }
    }

    // ---------------- Numeric validation ----------------

    public static void positiveInt(Integer value, String fieldName) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be > 0");
        }
    }

    public static void nonNegativeDouble(Double value, String fieldName) {
        if (value == null || value < 0) {
            throw new IllegalArgumentException(fieldName + " must be >= 0");
        }
    }

    // ---------------- Domain-specific ----------------

    public static void validEmail(String email) {
        notBlank(email, "Email");
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    public static void validPassword(String password) {
        notBlank(password, "Password");
        if (password.length() < MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                    "Password must be at least " + MIN_PASSWORD_LENGTH + " characters"
            );
        }
    }

    public static void validUsername(String username) {
        notBlank(username, "Username");
        maxLength(username, 50, "Username");
    }

    // ---------------- Date / range ----------------

    public static void validMonth(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }
    }

    public static void validYear(int year) {
        if (year < 1900 || year > 2100) {
            throw new IllegalArgumentException("Year out of valid range");
        }
    }
}
