package com.automation.utils;

import com.github.javafaker.Faker;
import java.util.Locale;

public class DataGenerator {

    // We initialize Faker with a US Locale to ensure standard English characters.
    // In a global company, you could parameterize this to test internationalization (i18n).
    private static final Faker faker = new Faker(new Locale("en-US"));

    private DataGenerator() {}

    public static String getFirstName() {
        return faker.name().firstName();
    }

    public static String getLastName() {
        return faker.name().lastName();
    }

    public static String getEmail() {
        // Faker's default email can sometimes generate invalid chars,
        // so we build a safe one using the name.
        return faker.name().username() + "@enterpriseqa.com";
    }

    public static String getPhoneNumber() {
        return faker.number().digits(10);
    }

    public static String getPassword() {
        return faker.internet().password(8, 16, true, true, true);
    }
}