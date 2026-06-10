package com.aimtech.listeners;

import com.aimtech.utils.DriverManager;
import org.testng.ISuite;
import org.testng.ISuiteListener;

/**
 * Opens one browser at suite start and closes it after all tests finish.
 * Used by the sequential end-to-end TestNG suite only.
 */
public class SequentialBrowserSessionListener implements ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        System.out.println();
        System.out.println("================================================================");
        System.out.println(" SEQUENTIAL SUITE START: " + suite.getName());
        System.out.println(" Single browser session — end-to-end flow");
        System.out.println("================================================================");

        DriverManager.initDriver();
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println();
        System.out.println("================================================================");
        System.out.println(" SEQUENTIAL SUITE END: Closing browser.");
        System.out.println("================================================================");

        DriverManager.quitDriver();
    }
}
