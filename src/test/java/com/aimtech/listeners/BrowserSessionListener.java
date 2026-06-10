package com.aimtech.listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;

/**
 * Logs suite lifecycle events for the independent test suite.
 * Browser lifecycle is managed per test via {@code @BeforeMethod} / {@code @AfterMethod} in {@link com.aimtech.tests.BaseTest}.
 */
public class BrowserSessionListener implements ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        System.out.println();
        System.out.println("================================================================");
        System.out.println(" SUITE START: " + suite.getName());
        System.out.println("================================================================");
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println();
        System.out.println("================================================================");
        System.out.println(" SUITE END: " + suite.getName());
        System.out.println("================================================================");
    }
}
