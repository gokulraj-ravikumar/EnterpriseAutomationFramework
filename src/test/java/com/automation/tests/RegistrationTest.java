package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.dataprovider.RegistrationDataProvider;
import com.automation.driver.DriverManager;
import com.automation.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class RegistrationTest extends BaseTest {

    @Test(dataProvider = "validRegistrationData", dataProviderClass = RegistrationDataProvider.class, groups = {"regression", "smoke"})
    public void verifySuccessfulUserRegistration(String fName, String lName, String email, String phone, String password) {

        // --- ARRANGE ---
        // Navigate to the target page
        DriverManager.getDriver().get("https://ecommerce-playground.lambdatest.io/index.php?route=account/register");
        RegistrationPage regPage = new RegistrationPage(DriverManager.getDriver());

        // --- ACT ---
        // Perform the business workflow
        regPage.fillPersonalDetails(fName, lName, email, phone);
        regPage.fillPasswordDetails(password);
        regPage.subscribeToNewsletter();
        regPage.agreeToPrivacyPolicy();
        regPage.clickContinue();

        // --- ASSERT ---
        // 1. HARD ASSERTION: If the URL doesn't contain "success", the registration completely failed.
        // We stop the test immediately because checking the success message is pointless if we aren't on the success page.
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("success"), "CRITICAL FAILURE: Did not navigate to the success page!");

        // 2. SOFT ASSERTION: Check non-critical UI elements.
        // If the header is wrong but the title is right, we want to know BOTH, not just the first one that failed.
        SoftAssert softAssert = new SoftAssert();

        String actualMessage = regPage.getSuccessMessage();
        String expectedMessage = "Your Account Has Been Created!";
        String pageTitle = DriverManager.getDriver().getTitle();

        softAssert.assertEquals(actualMessage, expectedMessage, "Success message text mismatch.");
        softAssert.assertTrue(pageTitle.contains("Account"), "Page title does not contain 'Account'.");

        // CRITICAL: We MUST call assertAll() at the end, otherwise the test will ALWAYS pass, even if soft assertions failed.
        softAssert.assertAll();
    }
}