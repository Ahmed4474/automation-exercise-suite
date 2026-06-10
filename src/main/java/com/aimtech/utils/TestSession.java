package com.aimtech.utils;

/**
 * Shared execution context for credentials created during TC-REG-01.
 * Holds credentials created during a test's own setup (e.g. TC-LOG-01, sequential TC-REG-01).
 */
public final class TestSession {

    private static String registeredEmail;
    private static String registeredPassword;
    private static String registeredName;

    private TestSession() {
    }

    public static void setRegisteredUser(String email, String password, String name) {
        registeredEmail = email;
        registeredPassword = password;
        registeredName = name;
    }

    public static String getRegisteredEmail() {
        return registeredEmail;
    }

    public static String getRegisteredPassword() {
        return registeredPassword;
    }

    public static String getRegisteredName() {
        return registeredName;
    }
}
