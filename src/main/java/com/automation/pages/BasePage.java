package com.automation.pages;

import com.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class BasePage {

    protected WebDriver driver;

    // Constructor to receive the ThreadLocal driver from the test
    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Centralized click method. Automatically waits for the element to be clickable.
     */
    protected void click(By locator) {
        WebElement element = WaitUtils.waitForElementClickable(driver, locator);
        element.click();
    }

    /**
     * Centralized sendKeys method. Clears the field first to avoid appending text.
     */
    protected void enterText(By locator, String text) {
        WebElement element = WaitUtils.waitForElementVisible(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Centralized getText method. Waits for visibility before reading.
     */
    protected String getText(By locator) {
        WebElement element = WaitUtils.waitForElementVisible(driver, locator);
        return element.getText();
    }

    /**
     * Safely checks or unchecks a checkbox based on the desired state.
     */
    protected void setCheckboxState(By locator, boolean shouldBeChecked) {
        WebElement element = WaitUtils.waitForElementVisible(driver, locator);
        // .isSelected() checks if the HTML DOM recognizes the box as checked
        if (element.isSelected() != shouldBeChecked) {
            element.click();
        }
    }

    /**
     * Handles standard HTML <select> dropdowns.
     */
    protected void selectDropdownByVisibleText(By locator, String visibleText) {
        WebElement element = WaitUtils.waitForElementVisible(driver, locator);
        Select dropdown = new Select(element);
        dropdown.selectByVisibleText(visibleText);
    }
}