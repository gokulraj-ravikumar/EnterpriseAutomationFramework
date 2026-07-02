package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {

    // --- LOCATORS ---
    private By firstNameInput = By.id("input-firstname");
    private By lastNameInput = By.id("input-lastname");
    private By emailInput = By.id("input-email");
    private By telephoneInput = By.id("input-telephone");
    private By passwordInput = By.id("input-password");
    private By passwordConfirmInput = By.id("input-confirm");

    /* * ADVANCED XPATH:
     * Modern UI frameworks often hide the actual <input type="radio"> to make it look pretty.
     * If you click the hidden input, Selenium throws ElementNotInteractableException.
     * Solution: We click the <label> that wraps the input using XPath 'for' attribute.
     */
    private By subscribeYesRadio = By.xpath("//label[@for='input-newsletter-yes']");
    private By privacyPolicyLabel = By.xpath("//label[@for='input-agree']");

    private By continueButton = By.xpath("//input[@value='Continue']");
    private By successMessage = By.xpath("//div[@id='content']/h1");

    // --- CONSTRUCTOR ---
    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    // --- ACTIONS ---
    public void fillPersonalDetails(String fName, String lName, String email, String phone) {
        enterText(firstNameInput, fName);
        enterText(lastNameInput, lName);
        enterText(emailInput, email);
        enterText(telephoneInput, phone);
    }

    public void fillPasswordDetails(String password) {
        enterText(passwordInput, password);
        enterText(passwordConfirmInput, password);
    }

    public void subscribeToNewsletter() {
        click(subscribeYesRadio);
    }

    public void agreeToPrivacyPolicy() {
        // We click the label directly to avoid interception issues
        setCheckboxState(privacyPolicyLabel, true);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}