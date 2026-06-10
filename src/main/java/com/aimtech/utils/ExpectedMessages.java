package com.aimtech.utils;

/**
 * Expected result messages defined in the task / PDF specifications.
 * Values are externalized in config.properties.
 */
public final class ExpectedMessages {

    private ExpectedMessages() {
    }

    public static String registrationSuccess() {
        return ConfigReader.get("expected.registration.success");
    }

    public static String registrationSuccessful() {
        return ConfigReader.get("expected.registration.successful");
    }

    public static String registrationFailed() {
        return ConfigReader.get("expected.registration.failed");
    }

    public static String validationErrorAppears() {
        return ConfigReader.get("expected.validation.error");
    }

    public static String missingFieldValidation() {
        return ConfigReader.get("expected.missing.field.validation");
    }

    public static String loginUnsuccessful() {
        return ConfigReader.get("expected.login.unsuccessful");
    }

    public static String cartEmpty() {
        return ConfigReader.get("expected.cart.empty");
    }
}
