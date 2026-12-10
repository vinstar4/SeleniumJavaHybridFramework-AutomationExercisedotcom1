package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

public class AccountDeletedPage extends BasePage {

    private final By accountDeletedHeading = By.cssSelector("[data-qa='account-deleted']");
    private final By continueButton = By.cssSelector("[data-qa='continue-button']");

    public AccountDeletedPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountDeletedDisplayed() {
        return isDisplayed(accountDeletedHeading);
    }

    public void clickContinue() {
        click(continueButton);
    }
}
