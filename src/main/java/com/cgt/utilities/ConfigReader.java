package com.cgt.utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final String CONFIG_FILE = "/config.properties";
    private static final Properties PROPERTIES = loadProperties();

    private ConfigReader() {
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = ConfigReader.class.getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new IllegalStateException("Missing classpath resource: " + CONFIG_FILE);
            }
            properties.load(input);
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read " + CONFIG_FILE, e);
        }
    }

    public static String getValue(String key) {
        String override = System.getProperty(key);
        String value = override == null || override.isBlank() ? PROPERTIES.getProperty(key) : override;
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("No value configured for property: " + key);
        }
        return value.trim();
    }
}