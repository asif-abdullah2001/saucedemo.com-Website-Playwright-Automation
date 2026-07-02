package com.saucedemo.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestConfig {

    private static final Properties PROPERTIES = loadProperties();

    private TestConfig() {
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream stream = TestConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (stream == null) {
                throw new IllegalStateException("config.properties not found on classpath");
            }
            properties.load(stream);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config.properties", e);
        }
        return properties;
    }

    public static String getBaseUrl() {
        return PROPERTIES.getProperty("base.url");
    }

    public static String getStandardUsername() {
        return PROPERTIES.getProperty("standard.username");
    }

    public static String getStandardPassword() {
        return PROPERTIES.getProperty("standard.password");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(PROPERTIES.getProperty("headless", "true"));
    }

    public static int getSlowMo() {
        return Integer.parseInt(PROPERTIES.getProperty("slow.mo", "0"));
    }

    public static int getTimeoutMs() {
        return Integer.parseInt(PROPERTIES.getProperty("timeout.ms", "10000"));
    }
}
