package com.aimtech.utils;

import org.testng.ITestResult;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Maps test case IDs to PDF-aligned reporting metadata for console and Surefire output.
 */
public final class TestCaseReport {

    private static final Pattern TEST_CASE_ID = Pattern.compile("^(TC-[A-Z]+-\\d+)");

    private TestCaseReport() {
    }

    public static Optional<String> extractTestCaseId(String description) {
        if (description == null || description.isBlank()) {
            return Optional.empty();
        }
        Matcher matcher = TEST_CASE_ID.matcher(description.trim());
        if (matcher.find()) {
            return Optional.of(matcher.group(1));
        }
        return Optional.empty();
    }

    public static String extractAction(String description) {
        if (description == null || description.isBlank()) {
            return "Execute test scenario";
        }
        int separator = description.indexOf(':');
        if (separator >= 0 && separator + 1 < description.length()) {
            return description.substring(separator + 1).trim();
        }
        return description.trim();
    }

    public static String displayName(String testCaseId, String description) {
        return switch (testCaseId) {
            case "TC-REG-02" -> "TC-REG-02 — Registration Negative";
            case "TC-REG-01" -> "TC-REG-01 — Registration Positive";
            case "TC-CART-01" -> "TC-CART-01 — Add Product To Cart";
            case "TC-CART-03" -> "TC-CART-03 — Remove Product From Cart";
            case "TC-LOG-02" -> "TC-LOG-02 — Login Negative";
            case "TC-LOG-01" -> "TC-LOG-01 — Login Positive";
            default -> description;
        };
    }

    public static List<String> expectedResults(String testCaseId) {
        return switch (testCaseId) {
            case "TC-REG-02" -> List.of(
                    "Validation error message displayed.",
                    "User remains on registration page."
            );
            case "TC-REG-01" -> List.of(
                    "Registration completed successfully.",
                    "Account created successfully.",
                    "User logged in successfully."
            );
            case "TC-CART-01" -> List.of(
                    "Product appears in cart.",
                    "Correct product name displayed.",
                    "Quantity = 1.",
                    "Correct price displayed."
            );
            case "TC-CART-03" -> List.of(
                    "Product removed successfully.",
                    "Cart empty message displayed."
            );
            case "TC-LOG-02" -> List.of(
                    "Login error message displayed.",
                    "User remains on login page."
            );
            case "TC-LOG-01" -> List.of(
                    "User redirected successfully.",
                    "Account name displayed in header."
            );
            default -> Collections.emptyList();
        };
    }

    public static List<String> actualResultsPassed(String testCaseId) {
        return expectedResults(testCaseId).stream()
                .map(expected -> expected.replaceFirst("\\.$", "") + " — Verified.")
                .toList();
    }

    public static void logTestStart(String testCaseId, String description) {
        String action = extractAction(description);
        List<String> expected = expectedResults(testCaseId);

        System.out.println();
        System.out.println("================================================================");
        System.out.println(" TEST CASE ID : " + testCaseId);
        System.out.println(" TEST         : " + displayName(testCaseId, description));
        System.out.println("----------------------------------------------------------------");
        System.out.println(" Action       : " + action);
        System.out.println("----------------------------------------------------------------");
        System.out.println(" Expected Result:");
        expected.forEach(line -> System.out.println("   • " + line));
        System.out.println("----------------------------------------------------------------");
    }

    public static void logTestResult(ITestResult result, String testCaseId, String screenshotPath) {
        boolean passed = result.getStatus() == ITestResult.SUCCESS;
        String status = passed ? "PASSED" : "FAILED";

        System.out.println(" Actual Result:");
        if (passed) {
            actualResultsPassed(testCaseId).forEach(line -> System.out.println("   • " + line));
        } else {
            Throwable throwable = result.getThrowable();
            if (throwable != null && throwable.getMessage() != null && !throwable.getMessage().isBlank()) {
                Arrays.stream(throwable.getMessage().split("\\R"))
                        .map(String::trim)
                        .filter(line -> !line.isBlank())
                        .forEach(line -> System.out.println("   • " + line));
            } else {
                System.out.println("   • One or more expected results were not met.");
            }
        }

        System.out.println("----------------------------------------------------------------");
        System.out.println(" RESULT       : " + status);
        if (screenshotPath != null) {
            System.out.println(" Screenshot   : " + screenshotPath);
        }
        System.out.println("================================================================");
    }

    public static void logAuxiliaryStep(String description) {
        System.out.println();
        System.out.println("----------------------------------------------------------------");
        System.out.println(" AUXILIARY STEP : " + description);
        System.out.println("----------------------------------------------------------------");
    }
}
