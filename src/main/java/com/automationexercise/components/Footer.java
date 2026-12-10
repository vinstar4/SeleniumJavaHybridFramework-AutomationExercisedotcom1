package com.automationexercise.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

/** The footer shown at the bottom of every page, containing the subscription form. */
public class Footer extends BasePage {

    private final By subscriptionHeading = By.xpath("//footer//h2[text()='Subscription']");
    private final By subscriptionEmailInput = By.id("susbscribe_email");
    private final By subscribeButton = By.id("subscribe");
    private final By subscriptionSuccessMessage = By.xpath("//div[@class='alert-success alert']");

    public Footer(WebDriver driver) {
        super(driver);
    }

    public void scrollToFooter() {
        scrollToBottom();
    }

    public boolean isSubscriptionHeadingDisplayed() {
        return isDisplayed(subscriptionHeading);
    }

    public void subscribe(String email) {
        type(subscriptionEmailInput, email);
        click(subscribeButton);
    }

    public boolean isSubscriptionSuccessMessageDisplayed() {
        return isDisplayed(subscriptionSuccessMessage);
    }
}
