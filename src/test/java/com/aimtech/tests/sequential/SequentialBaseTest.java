package com.aimtech.tests.sequential;

import com.aimtech.utils.StepLogger;

/**
 * Base class for sequential end-to-end tests.
 * Browser lifecycle is managed by {@link com.aimtech.listeners.SequentialBrowserSessionListener}.
 */
public abstract class SequentialBaseTest {

    protected void logCheckpoint(String description) {
        StepLogger.checkpoint(description);
    }
}
