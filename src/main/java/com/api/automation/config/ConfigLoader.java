package com.api.automation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration class for API testing framework
 */
public class ConfigLoader {

    private static Properties properties;

    static {
        loadProperties();
    }

    private static void loadProperties() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) {
            properties.load(fis);
        } catch (IOException e) {
            System.out.println("Config file not found, using default values");
        }
    }

    public static String getBaseUrl() {
        return properties.getProperty("base.url", "https://openlibrary.org");
    }

    public static String getEnvironment() {
        return properties.getProperty("environment", "dev");
    }

    public static int getTimeout() {
        return Integer.parseInt(properties.getProperty("timeout", "10"));
    }

    public static boolean getLogRequest() {
        return Boolean.parseBoolean(properties.getProperty("log.request", "true"));
    }

    public static boolean getLogResponse() {
        return Boolean.parseBoolean(properties.getProperty("log.response", "true"));
    }

    public static String getProperty(String key) {
        return properties.getProperty(key, "");
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
