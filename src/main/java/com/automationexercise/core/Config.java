package com.automationexercise.core;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

/**
 * Reads settings from src/test/resources/config.properties (loaded once).
 * Any setting can be overridden from the command line, e.g. mvn test -Dbrowser=firefox
 */
public final class Config {

    private static final String FILE_NAME = "config.properties";
    private static final Properties PROPERTIES = load();

    private Config() {
    }

    public static String get(String key) {
        String value = System.getProperty(key, PROPERTIES.getProperty(key));
        if (value == null) {
            throw new IllegalArgumentException("Missing setting '" + key + "' in " + FILE_NAME);
        }
        return value.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    private static Properties load() {
        try (InputStream input = Config.class.getClassLoader().getResourceAsStream(FILE_NAME)) {
            if (input == null) {
                throw new IllegalStateException(FILE_NAME + " not found on the classpath (expected in src/test/resources)");
            }
            Properties properties = new Properties();
            properties.load(input);
            return properties;
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + FILE_NAME, e);
        }
    }
}
