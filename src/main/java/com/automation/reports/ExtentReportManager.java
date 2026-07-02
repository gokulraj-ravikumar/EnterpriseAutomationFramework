package com.automation.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.util.Objects;

public class ExtentReportManager {

    private static ExtentReports extent;

    private ExtentReportManager() {}

    public static void initReports() {
        if (Objects.isNull(extent)) {
            extent = new ExtentReports();
            // Saves the report in the root of the project
            ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir") + "/index.html");

            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Enterprise Automation Report");
            spark.config().setReportName("LambdaTest Regression Suite");

            extent.attachReporter(spark);
        }
    }

    public static void flushReports() {
        if (Objects.nonNull(extent)) {
            extent.flush(); // Actually writes the report to the hard drive
        }
    }

    public static ExtentReports getExtent() {
        return extent;
    }
}