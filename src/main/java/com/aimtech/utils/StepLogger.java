package com.aimtech.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Logs test steps to the console and captures screenshots at validation checkpoints only.
 */
public final class StepLogger {

    private static final AtomicInteger STEP_COUNTER = new AtomicInteger(0);
    private static final Path CHECKPOINT_DIR = Paths.get("screenshots", "checkpoints");

    private StepLogger() {
    }

    public static void log(String stepDescription) {
        int stepNumber = STEP_COUNTER.incrementAndGet();
        System.out.printf("[STEP %02d] %s%n", stepNumber, stepDescription);
    }

    public static void checkpoint(String description) {
        log(description);
        captureCheckpointScreenshot(description);
    }

    public static void resetStepCounter() {
        STEP_COUNTER.set(0);
    }

    private static void captureCheckpointScreenshot(String description) {
        try {
            if (DriverManager.getDriver() == null) {
                return;
            }

            Files.createDirectories(CHECKPOINT_DIR);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String safeLabel = description
                    .toLowerCase()
                    .replaceAll("[^a-z0-9]+", "_")
                    .replaceAll("^_|_$", "");
            if (safeLabel.length() > 60) {
                safeLabel = safeLabel.substring(0, 60);
            }

            String fileName = String.format("%s_%s.png", safeLabel, timestamp);
            Path filePath = CHECKPOINT_DIR.resolve(fileName);

            var screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);
            Files.copy(screenshot.toPath(), filePath);

            System.out.println("  Screenshot: " + filePath);
        } catch (IOException e) {
            System.err.println("  Screenshot failed: " + e.getMessage());
        } catch (WebDriverException e) {
            System.err.println("  Screenshot skipped: browser session is no longer available.");
        }
    }
}
