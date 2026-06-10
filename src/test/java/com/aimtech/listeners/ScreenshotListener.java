package com.aimtech.listeners;

import com.aimtech.utils.ScreenshotManager;
import com.aimtech.utils.TestCaseReport;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Optional;

/**
 * Captures one screenshot per main test case and prints PDF-aligned execution reports.
 * Screenshots are taken in {@link #afterInvocation} so the browser is still open before
 * {@code @AfterMethod} teardown in the Independent suite.
 */
public class ScreenshotListener implements ISuiteListener, ITestListener, IInvokedMethodListener {

    private static final ThreadLocal<String> SCREENSHOT_PATH = new ThreadLocal<>();

    @Override
    public void onStart(ISuite suite) {
        ScreenshotManager.prepareForSuite(suite.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        SCREENSHOT_PATH.remove();
        String description = describeTest(result);
        Optional<String> testCaseId = TestCaseReport.extractTestCaseId(description);

        if (testCaseId.isPresent()) {
            TestCaseReport.logTestStart(testCaseId.get(), description);
        } else {
            TestCaseReport.logAuxiliaryStep(description);
        }
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (!method.isTestMethod()) {
            return;
        }

        String description = describeTest(testResult);
        Optional<String> testCaseId = TestCaseReport.extractTestCaseId(description);
        if (testCaseId.isPresent()) {
            SCREENSHOT_PATH.set(ScreenshotManager.captureTestCaseScreenshot(testCaseId.get()));
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        finishTest(result, true);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        finishTest(result, false);
    }

    private void finishTest(ITestResult result, boolean passed) {
        String description = describeTest(result);
        Optional<String> testCaseId = TestCaseReport.extractTestCaseId(description);

        String screenshotPath = SCREENSHOT_PATH.get();
        SCREENSHOT_PATH.remove();

        if (testCaseId.isPresent()) {
            TestCaseReport.logTestResult(result, testCaseId.get(), screenshotPath);
        } else if (!passed) {
            System.out.println(" AUXILIARY STEP FAILED: " + description);
            if (result.getThrowable() != null && result.getThrowable().getMessage() != null) {
                System.out.println("   • " + result.getThrowable().getMessage());
            }
        } else {
            System.out.println(" AUXILIARY STEP PASSED: " + description);
        }
    }

    private String describeTest(ITestResult result) {
        String description = result.getMethod().getDescription();
        if (description != null && !description.isBlank()) {
            return description;
        }
        return result.getName();
    }
}
