package com.aimtech.tests;

import com.aimtech.utils.DriverManager;
import com.aimtech.utils.StepLogger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Each test method runs in its own browser session for independent execution and reporting.
 */
public abstract class BaseTest {

    @BeforeMethod
    public void setUp() {
        StepLogger.resetStepCounter();
        DriverManager.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    protected void logCheckpoint(String description) {
        StepLogger.checkpoint(description);
    }
}
