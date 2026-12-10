package com.automationexercise.utils;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ScreenshotUtil {

    private static final Path SCREENSHOT_FOLDER = Path.of(System.getProperty("user.dir"), "reports", "screenshots");

    private ScreenshotUtil() {
    }

    /** Saves a screenshot to reports/screenshots/<name>_<timestamp>.png and returns the file. */
    public static File capture(WebDriver driver, String name) {
        File temp = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Path destination = SCREENSHOT_FOLDER.resolve(name + "_" + System.currentTimeMillis() + ".png");
        try {
            Files.createDirectories(SCREENSHOT_FOLDER);
            Files.copy(temp.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save screenshot to " + destination, e);
        }
        return destination.toFile();
    }
}
