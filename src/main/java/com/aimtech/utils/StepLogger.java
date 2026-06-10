package com.aimtech.utils;

/**
 * Reserved for lightweight step notes. Screenshots are captured once per test case
 * by {@link com.aimtech.listeners.ScreenshotListener}.
 */
public final class StepLogger {

    private StepLogger() {
    }

    public static void log(String stepDescription) {
        // Intentionally quiet — structured reporting is handled by ScreenshotListener.
    }

    public static void checkpoint(String description) {
        log(description);
    }

    public static void resetStepCounter() {
        // No-op — step counters are no longer used.
    }
}
