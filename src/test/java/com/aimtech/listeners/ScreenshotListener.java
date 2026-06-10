package com.aimtech.listeners;

import com.aimtech.utils.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println();
        System.out.println("----------------------------------------------------------------");
        System.out.println(" TEST START: " + describeTest(result));
        System.out.println("----------------------------------------------------------------");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println(" TEST PASSED: " + describeTest(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println(" TEST FAILED: " + describeTest(result));
        captureFailureScreenshot(result);
    }

    private String describeTest(ITestResult result) {
        String description = result.getMethod().getDescription();
        if (description != null && !description.isBlank()) {
            return description;
        }
        return result.getName();
    }

    private void captureFailureScreenshot(ITestResult result) {
        if (!DriverManager.isDriverInitialized()) {
            System.err.println("[ScreenshotListener] Skipped failure screenshot — browser is not open.");
            return;
        }

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String testName = result.getName();
        String filePath = "screenshots/failures/" + testName + "_" + timestamp + ".png";

        try {
            Files.createDirectories(Paths.get("screenshots/failures"));
            var screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);
            Files.copy(screenshot.toPath(), Paths.get(filePath));
            System.out.println("[ScreenshotListener] Failure screenshot saved: " + filePath);
        } catch (IOException e) {
            System.err.println("[ScreenshotListener] Failed to capture screenshot: " + e.getMessage());
        } catch (WebDriverException e) {
            System.err.println("[ScreenshotListener] Skipped failure screenshot — browser session is no longer available.");
        }
    }
}
