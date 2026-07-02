package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    // 1. Locators are completely private (Encapsulation)
    // We use standard By locators, not PageFactory @FindBy
    private By searchBox = By.name("search");
    private By searchButton = By.xpath("//div[@id='search']//button[@class='type-text']");

    // 2. Constructor
    public HomePage(WebDriver driver) {
        super(driver); // Passes the driver to BasePage
    }

    // 3. Public Action Methods for tests to use
    public void searchForProduct(String productName) {
        // We use the methods inherited from BasePage, NOT raw driver.findElement
        enterText(searchBox, productName);
        click(searchButton);
    }

    public String getHomePageTitle() {
        return driver.getTitle();
    }
}