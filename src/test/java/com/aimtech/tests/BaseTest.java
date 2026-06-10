package com.aimtech.tests;

import com.aimtech.utils.StepLogger;

/**
 * Base class for all tests. Browser lifecycle is managed by
 * {@link com.aimtech.listeners.BrowserSessionListener} so every test runs
 * in the same browser session from start to finish.
 */
public abstract class BaseTest {

    protected void logCheckpoint(String description) {
        StepLogger.checkpoint(description);
    }
}
