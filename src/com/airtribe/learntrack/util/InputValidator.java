package com.airtribe.learntrack.util;

public class InputValidator {

    private InputValidator() {}

    /** Returns true if the string is non-null and not blank. */
    public static boolean isNonBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /** Basic email format check (contains @ and a dot after it). */
    public static boolean isValidEmail(String email) {
        if (!isNonBlank(email)) return false;
        int atIndex = email.indexOf('@');
        return atIndex > 0 && email.indexOf('.', atIndex) > atIndex + 1;
    }

    /** Returns true if value is greater than zero. */
    public static boolean isPositive(int value) {
        return value > 0;
    }
}

