package com.automation.utils;

import com.automation.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    // Prevent instantiation
    private WaitUtils() {}

    private static WebDriverWait getWait(WebDriver driver) {
        int timeout = Integer.parseInt(ConfigReader.getProperty("explicitWait"));
        return new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    /**
     * Waits for an element to be present in the DOM AND visible on the screen.
     */
    public static WebElement waitForElementVisible(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits for an element to be visible AND enabled such that you can click it.
     */
    public static WebElement waitForElementClickable(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.elementToBeClickable(locator));
    }
}