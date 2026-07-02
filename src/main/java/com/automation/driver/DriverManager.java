package com.automation.driver;

import org.openqa.selenium.WebDriver;

public class DriverManager {

    // Prevent instantiation of this utility class by making the constructor private
    private DriverManager() {}

    // The core container that isolates WebDrivers to specific execution threads
    private static ThreadLocal<WebDriver> dr = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return dr.get();
    }

    public static void setDriver(WebDriver driverRef) {
        dr.set(driverRef);
    }

    public static void unload() {
        dr.remove();
    }
}