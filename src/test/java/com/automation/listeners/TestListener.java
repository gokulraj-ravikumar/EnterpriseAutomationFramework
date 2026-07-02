package com.automation.listeners;

import com.automation.reports.ExtentLogger;
import com.automation.reports.ExtentReportManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Arrays;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.initReports();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentLogger.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentLogger.pass(result.getMethod().getMethodName() + " passed successfully.");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // Log the failure reason (the stack trace)
        ExtentLogger.fail(Arrays.toString(result.getThrowable().getStackTrace()));
        // Log the screenshot
        ExtentLogger.fail(result.getMethod().getMethodName() + " FAILED. Screenshot attached.");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentLogger.skip(result.getMethod().getMethodName() + " was skipped.");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flushReports();
        ExtentLogger.unload(); // Prevent memory leaks
    }
}