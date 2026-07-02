package com.automation.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int count = 0;
    // Enterprise Standard: Retry a flaky test a MAXIMUM of 1 or 2 times.
    private static final int MAX_RETRY = 1;

    @Override
    public boolean retry(ITestResult iTestResult) {
        if (!iTestResult.isSuccess()) {
            if (count < MAX_RETRY) {
                count++;
                System.out.println("Retrying test: " + iTestResult.getName() + " for the " + count + " time.");
                return true; // Tells TestNG to re-run the test
            }
        }
        return false; // Tells TestNG to stop retrying and accept the failure
    }
}