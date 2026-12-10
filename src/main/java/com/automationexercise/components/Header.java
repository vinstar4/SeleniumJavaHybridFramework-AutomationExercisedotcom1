package com.automationexercise.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

/** The navigation bar shown at the top of every page. */
public class Header extends BasePage {

    private final By homeLink = By.cssSelector("header a[href='/']");
    private final By productsLink = By.cssSelector("header a[href='/products']");
    private final By cartLink = By.cssSelector("header a[href='/view_cart']");
    private final By signupLoginLink = By.cssSelector("header a[href='/login']");
    private final By testCasesLink = By.cssSelector("header a[href='/test_cases']");
    private final By contactUsLink = By.cssSelector("header a[href='/contact_us']");
    private final By logoutLink = By.cssSelector("header a[href='/logout']");
    private final By deleteAccountLink = By.cssSelector("header a[href='/delete_account']");
    private final By loggedInAsText = By.xpath("//header//a[contains(., 'Logged in as')]");

    public Header(WebDriver driver) {
        super(driver);
    }

    public void clickHome() {
        click(homeLink);
    }

    public void clickProducts() {
        click(productsLink);
    }

    public void clickCart() {
        click(cartLink);
    }

    public void clickSignupLogin() {
        click(signupLoginLink);
    }

    public void clickTestCases() {
        click(testCasesLink);
    }

    public void clickContactUs() {
        click(contactUsLink);
    }

    public void clickLogout() {
        click(logoutLink);
    }

    public void clickDeleteAccount() {
        click(deleteAccountLink);
    }

    public boolean isLoggedInAsDisplayed() {
        return isDisplayed(loggedInAsText);
    }
}
