package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

/** The 'Signup / Login' page: login form on the left, new user signup form on the right. */
public class LoginPage extends BasePage {

    // Login form
    private final By loginHeading = By.xpath("//div[@class='login-form']/h2");
    private final By loginEmailInput = By.cssSelector("input[data-qa='login-email']");
    private final By loginPasswordInput = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By loginErrorMessage = By.cssSelector("form[action='/login'] p");

    // Signup form
    private final By signupHeading = By.xpath("//div[@class='signup-form']/h2");
    private final By signupNameInput = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailInput = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private final By signupErrorMessage = By.xpath("//div[@class='signup-form']//p");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginFormDisplayed() {
        return isDisplayed(loginHeading);
    }

    public String getLoginHeading() {
        return getText(loginHeading);
    }

    public String getSignupHeading() {
        return getText(signupHeading);
    }

    public void login(String email, String password) {
        type(loginEmailInput, email);
        type(loginPasswordInput, password);
        click(loginButton);
    }

    public String getLoginErrorMessage() {
        return getText(loginErrorMessage);
    }

    public void signup(String name, String email) {
        type(signupNameInput, name);
        type(signupEmailInput, email);
        click(signupButton);
    }

    public String getSignupErrorMessage() {
        return getText(signupErrorMessage);
    }
}
