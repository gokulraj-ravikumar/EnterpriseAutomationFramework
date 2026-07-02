package com.automation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    // Static property instance so it belongs to the class, not an object.
    private static Properties properties;

    // A static block runs exactly ONCE when the class is loaded into the JVM memory.
    static {
        try {
            // System.getProperty("user.dir") dynamically gets your project's root folder path
            String path = System.getProperty("user.dir") + "/src/main/resources/config.properties";
            FileInputStream fileInputStream = new FileInputStream(path);

            properties = new Properties();
            properties.load(fileInputStream);

            fileInputStream.close(); // Prevent memory leaks
        } catch (IOException e) {
            e.printStackTrace();
            // We crash the framework on purpose if the config file is missing.
            // There is no point running tests if we don't know the URL.
            throw new RuntimeException("Failed to load config.properties file!");
        }
    }

    /**
     * Fetches the value for a given key from the properties file.
     * @param key The property key (e.g., "browser")
     * @return The property value
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value != null) {
            return value.trim(); // .trim() removes any accidental spaces the user left in the file
        } else {
            throw new RuntimeException("Property key '" + key + "' is not found in config.properties. Please check your spelling.");
        }
    }
}