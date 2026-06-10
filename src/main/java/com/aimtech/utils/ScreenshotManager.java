package com.aimtech.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.stream.Stream;

/**
 * Manages per-suite screenshot folders and one screenshot per test case.
 */
public final class ScreenshotManager {

    public static final Path INDEPENDENT_DIR = Paths.get("screenshots", "independent");
    public static final Path SEQUENTIAL_DIR = Paths.get("screenshots", "sequential");

    private static Path activeDirectory = INDEPENDENT_DIR;

    private ScreenshotManager() {
    }

    public static void prepareForSuite(String suiteName) {
        activeDirectory = suiteName.toLowerCase().contains("sequential")
                ? SEQUENTIAL_DIR
                : INDEPENDENT_DIR;
        cleanDirectory(activeDirectory);
        System.out.println("[ScreenshotManager] Screenshot folder prepared: " + activeDirectory);
    }

    public static Path getActiveDirectory() {
        return activeDirectory;
    }

    public static void cleanDirectory(Path directory) {
        try {
            if (Files.exists(directory)) {
                try (Stream<Path> paths = Files.walk(directory)) {
                    paths.sorted(Comparator.reverseOrder())
                            .filter(path -> !path.equals(directory))
                            .forEach(path -> {
                                try {
                                    Files.deleteIfExists(path);
                                } catch (IOException e) {
                                    throw new UncheckedIOException(e);
                                }
                            });
                }
            }
            Files.createDirectories(directory);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to clean screenshot directory: " + directory, e);
        }
    }

    public static String captureTestCaseScreenshot(String testCaseId) {
        if (!DriverManager.isDriverInitialized()) {
            return null;
        }

        String fileName = testCaseId + ".png";
        Path filePath = activeDirectory.resolve(fileName);

        try {
            var screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);
            Files.copy(screenshot.toPath(), filePath);
            return filePath.toString();
        } catch (IOException e) {
            System.err.println("[ScreenshotManager] Failed to save screenshot for " + testCaseId
                    + ": " + e.getMessage());
        } catch (WebDriverException e) {
            System.err.println("[ScreenshotManager] Skipped screenshot for " + testCaseId
                    + " — browser session is no longer available.");
        }
        return null;
    }
}
