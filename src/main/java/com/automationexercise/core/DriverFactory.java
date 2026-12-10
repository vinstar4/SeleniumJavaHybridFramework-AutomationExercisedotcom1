package com.automationexercise.core;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.automationexercise.utils.AdBlocker;

/** Creates, holds and closes the single browser session used by the tests. */
public final class DriverFactory {

    private static final String BRAVE_PATH = "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe";

    private static WebDriver driver;

    private DriverFactory() {
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static WebDriver startBrowser() {
        String browser = Config.get("browser").toLowerCase();
        System.out.println("**** Starting browser: " + browser);

        driver = switch (browser) {
            case "chrome" -> startChrome();
            case "edge" -> startEdge();
            case "firefox" -> startFirefox();
            case "brave" -> startBrave();
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + browser + "'. Use chrome, edge, firefox or brave.");
        };

        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Config.getInt("pageLoadTimeout")));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Config.getInt("implicitWait")));

        driver.get(Config.get("baseUrl"));
        AdBlocker.removeAds(driver);

        return driver;
    }

    public static void quitBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private static WebDriver startChrome() {
        ChromeOptions options = new ChromeOptions();
        if (Config.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        ChromeDriver chrome = new ChromeDriver(options);
        if (Config.getBoolean("blockAds")) {
            AdBlocker.blockAdRequests(chrome);
        }
        return chrome;
    }

    private static WebDriver startEdge() {
        EdgeOptions options = new EdgeOptions();
        if (Config.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        EdgeDriver edge = new EdgeDriver(options);
        if (Config.getBoolean("blockAds")) {
            AdBlocker.blockAdRequests(edge);
        }
        return edge;
    }

    private static WebDriver startFirefox() {
        FirefoxOptions options = new FirefoxOptions();
        if (Config.getBoolean("headless")) {
            options.addArguments("-headless");
        }
        FirefoxDriver firefox = new FirefoxDriver(options);
        if (Config.getBoolean("blockAds")) {
            AdBlocker.installFirefoxAdBlocker(firefox, Config.get("firefoxAdBlockerXpi"));
        }
        return firefox;
    }

    /** Brave blocks ads on its own (Brave Shields), so no extra ad blocking is needed. */
    private static WebDriver startBrave() {
        ChromeOptions options = new ChromeOptions();
        options.setBinary(BRAVE_PATH);
        return new ChromeDriver(options);
    }
}
