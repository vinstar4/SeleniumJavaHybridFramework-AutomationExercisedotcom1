package com.automationexercise.utils;

import java.io.File;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Keeps Google ads on automationexercise.com from getting in the way of tests.
 * 1. blockAdRequests / installFirefoxAdBlocker - stop ads from loading at all.
 * 2. removeAds / dismissVignette - clean up anything that still gets through.
 */
public final class AdBlocker {

    private static final List<String> AD_URL_PATTERNS = List.of(
            "*googlesyndication.com*",
            "*doubleclick.net*",
            "*googleadservices.com*",
            "*googletagservices.com*",
            "*adservice.google.*",
            "*fundingchoicesmessages.google.com*",
            "*google-analytics.com*",
            "*googletagmanager.com*");

    private static final String AD_SELECTORS = "ins.adsbygoogle, iframe[id^='aswift'], iframe[id^='google_ads'],"
            + " iframe[src*='googlesyndication'], iframe[src*='doubleclick'], .grippy-host, #ad_position_box, #google_esf";

    private static final String VIGNETTE_FRAGMENT = "#google_vignette";

    private AdBlocker() {
    }

    /** Chrome / Edge: block ad network requests through the Chrome DevTools Protocol. */
    public static void blockAdRequests(ChromiumDriver driver) {
        try {
            driver.executeCdpCommand("Network.enable", Map.of());
            driver.executeCdpCommand("Network.setBlockedURLs", Map.of("urls", AD_URL_PATTERNS));
            System.out.println("**** Ad requests blocked");
        } catch (Exception e) {
            System.out.println("**** Could not block ad requests: " + e.getMessage());
        }
    }

    /** Firefox: install an ad-blocker add-on (.xpi, e.g. uBlock Origin) if the file exists. */
    public static void installFirefoxAdBlocker(FirefoxDriver driver, String xpiPath) {
        File xpi = new File(System.getProperty("user.dir"), xpiPath);
        if (xpi.exists()) {
            driver.installExtension(xpi.toPath(), true);
            System.out.println("**** Installed Firefox ad blocker: " + xpi.getName());
        } else {
            System.out.println("**** Firefox ad blocker not found at " + xpi.getAbsolutePath()
                    + " - only removing ads from the page");
        }
    }

    /** Removes ad elements from the page and adds CSS that hides any that load later. */
    public static void removeAds(WebDriver driver) {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "const selectors = arguments[0];"
                            + "document.querySelectorAll(selectors).forEach(e => e.remove());"
                            + "if (!document.getElementById('hide-ads')) {"
                            + "  const style = document.createElement('style');"
                            + "  style.id = 'hide-ads';"
                            + "  style.textContent = selectors + ' { display: none !important; }';"
                            + "  (document.head || document.documentElement).appendChild(style);"
                            + "}",
                    AD_SELECTORS);
        } catch (Exception e) {
            // the page may be in the middle of loading; the next action will try again
        }
    }

    /** A full-screen "vignette" ad adds #google_vignette to the URL; reloading without it removes the ad. */
    public static void dismissVignette(WebDriver driver) {
        try {
            String url = driver.getCurrentUrl();
            if (url != null && url.contains(VIGNETTE_FRAGMENT)) {
                driver.navigate().to(url.replace(VIGNETTE_FRAGMENT, ""));
            }
        } catch (Exception e) {
            // the page may be in the middle of loading; the next action will try again
        }
    }
}
