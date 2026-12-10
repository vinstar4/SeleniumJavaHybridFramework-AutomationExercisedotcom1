package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

public class AccountCreatedPage extends BasePage {

    private final By accountCreatedHeading = By.cssSelector("[data-qa='account-created']");
    private final By continueButton = By.cssSelector("[data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountCreatedDisplayed() {
        return isDisplayed(accountCreatedHeading);
    }

    public void clickContinue() {
        click(continueButton);
    }
}
