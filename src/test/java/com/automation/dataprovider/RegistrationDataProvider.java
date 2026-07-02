package com.automation.dataprovider;

import com.automation.utils.DataGenerator;
import org.testng.annotations.DataProvider;

public class RegistrationDataProvider {

    /**
     * A DataProvider must return a 2D Object Array: Object[][]
     * Rows represent the number of times the test will run.
     * Columns represent the parameters passed to the test method.
     */
    @DataProvider(name = "validRegistrationData", parallel = true)
    public static Object[][] getValidRegistrationData() {
        return new Object[][] {
                // Test Execution 1: Random User 1
                {
                        DataGenerator.getFirstName(),
                        DataGenerator.getLastName(),
                        DataGenerator.getEmail(),
                        DataGenerator.getPhoneNumber(),
                        "StrictPass123!"
                },
                // Test Execution 2: Random User 2
                {
                        DataGenerator.getFirstName(),
                        DataGenerator.getLastName(),
                        DataGenerator.getEmail(),
                        DataGenerator.getPhoneNumber(),
                        "AnotherPass456!"
                }
        };
    }
}