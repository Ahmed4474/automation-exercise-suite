package com.aimtech.listeners;

import com.aimtech.utils.DriverManager;
import com.aimtech.utils.StepLogger;
import org.testng.ISuite;
import org.testng.ISuiteListener;

/**
 * Opens the browser once at suite start and closes it after all tests finish.
 * Enables a single continuous A-to-Z execution flow.
 */
public class BrowserSessionListener implements ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        System.out.println();
        System.out.println("================================================================");
        System.out.println(" SUITE START: " + suite.getName());
        System.out.println(" Single browser session — A to Z sequential flow");
        System.out.println("================================================================");

        StepLogger.resetStepCounter();
        DriverManager.initDriver();
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println();
        System.out.println("================================================================");
        System.out.println(" SUITE END: Closing browser.");
        System.out.println("================================================================");

        DriverManager.quitDriver();
    }
}
