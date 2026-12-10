package com.automationexercise.core;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automationexercise.utils.AdBlocker;

/** Common actions shared by every page object. Every action waits for the element first. */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.getInt("explicitWait")));
    }

    protected void click(By locator) {
        clearAds();
        WebElement element = waitForClickable(locator);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            // an ad or overlay is still covering the element: remove it and click with JavaScript
            AdBlocker.removeAds(driver);
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", element);
        }
        // No ad clean-up after the click: if the click opened a JavaScript alert,
        // touching the page would make the browser dismiss it. The next action cleans up instead.
    }

    protected void type(By locator, String text) {
        clearAds();
        WebElement element = waitForClickable(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void hover(By locator) {
        clearAds();
        new Actions(driver).moveToElement(waitForVisible(locator)).perform();
    }

    protected void selectByVisibleText(By locator, String text) {
        new Select(waitForVisible(locator)).selectByVisibleText(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    /** Returns true if the element becomes visible within the explicit wait, false otherwise. */
    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean isCurrentUrlEndingWith(String path) {
        try {
            return wait.until(d -> d.getCurrentUrl().endsWith(path));
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    private void clearAds() {
        AdBlocker.dismissVignette(driver);
        AdBlocker.removeAds(driver);
    }
}
