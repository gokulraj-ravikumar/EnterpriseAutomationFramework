package com.automation.reports;

import com.automation.utils.ScreenshotUtils;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

public class ExtentLogger {

    private ExtentLogger() {}

    // Just like WebDriver, ExtentTest MUST be ThreadLocal for parallel execution!
    private static ThreadLocal<ExtentTest> extTest = new ThreadLocal<>();

    public static void createTest(String testName) {
        ExtentTest test = ExtentReportManager.getExtent().createTest(testName);
        extTest.set(test);
    }

    public static void pass(String message) {
        extTest.get().pass(message);
//        extTest.get().pass(message, MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotUtils.getBase64Image()).build());
    }


    public static void fail(String message) {
        // Attaches the Base64 screenshot directly to the failed test log
        extTest.get().fail(message,
                MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotUtils.getBase64Image()).build());
    }

    public static void skip(String message) {
        extTest.get().skip(message);
    }

    public static void unload() {
        extTest.remove();
    }
}