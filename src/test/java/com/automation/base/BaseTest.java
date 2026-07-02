package com.automation.base;

import com.automation.config.ConfigReader;
import com.automation.driver.DriverFactory;
import com.automation.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {

    /**
     * Initializes the WebDriver before every test method.
     * @param browser Name of the browser passed from testng.xml.
     * If not provided, it falls back to config.properties.
     */
        @Parameters("browser")
        @BeforeMethod
        public void setUp(@Optional String browser) {
            // 1. Determine which browser to use (XML takes priority, then properties file)
            String targetBrowser = (browser != null) ? browser : ConfigReader.getProperty("browser");

            // 2. Headless mode is useful for CI/CD pipelines or when you don't need to see the browser UI.
            boolean isHeadless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));
            WebDriver driver = DriverFactory.createDriverInstance(targetBrowser, isHeadless);

            // 3. Hand the driver to our ThreadLocal manager
            DriverManager.setDriver(driver);

            // 4. Apply global configurations
            int implicitWait = Integer.parseInt(ConfigReader.getProperty("implicitWait"));
            DriverManager.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

            // 5. Navigate to the application
            DriverManager.getDriver().get(ConfigReader.getProperty("url"));
        }

    /**
     * Cleans up the WebDriver and ThreadLocal memory after every test.
     */
    @AfterMethod
    public void tearDown() {
        if (DriverManager.getDriver() != null) {
            DriverManager.getDriver().quit(); // Closes the browser
            DriverManager.unload(); // CLEARS THE THREAD - Critical for parallel execution
        }
    }
}