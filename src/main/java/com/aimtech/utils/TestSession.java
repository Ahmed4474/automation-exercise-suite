package com.aimtech.utils;

/**
 * Holds credentials created during registration so later tests in the same
 * browser session can reuse the registered account.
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
