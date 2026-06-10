package org.example.playwright.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Properties;

public final class TestDataProperties {

    private static final String RESOURCE_NAME = "testdata.properties";

    private TestDataProperties() {
        // Utility class, prevent instantiation
    }

    public static Properties load() {
        try (InputStream inputStream = TestDataProperties.class.getClassLoader().getResourceAsStream(RESOURCE_NAME)) {
            if (inputStream == null) {
                throw new IllegalStateException("Missing test resource: " + RESOURCE_NAME);
            }

            Properties properties = new Properties();
            properties.load(inputStream);
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load test data properties", e);
        }
    }

    public static String getProp(Properties properties, String key) {
        String value = properties.getProperty(key);
        return Objects.requireNonNull(value, "Missing required property: " + key);
    }
}
