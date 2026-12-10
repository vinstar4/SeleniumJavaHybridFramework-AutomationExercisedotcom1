package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

public class ContactUsPage extends BasePage {

    private final By getInTouchHeading = By.xpath("//h2[text()='Get In Touch']");
    private final By nameInput = By.cssSelector("input[data-qa='name']");
    private final By emailInput = By.cssSelector("input[data-qa='email']");
    private final By subjectInput = By.cssSelector("input[data-qa='subject']");
    private final By messageInput = By.cssSelector("textarea[data-qa='message']");
    private final By uploadFileInput = By.cssSelector("input[name='upload_file']");
    private final By submitButton = By.cssSelector("input[data-qa='submit-button']");
    private final By successMessage = By.cssSelector(".status.alert.alert-success");
    private final By homeButton = By.cssSelector("a.btn.btn-success");

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isContactUsPageDisplayed() {
        return isDisplayed(getInTouchHeading);
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        type(nameInput, name);
        type(emailInput, email);
        type(subjectInput, subject);
        type(messageInput, message);
    }

    /** @param absoluteFilePath full path of the file to upload */
    public void uploadFile(String absoluteFilePath) {
        waitForVisible(uploadFileInput).sendKeys(absoluteFilePath);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public void clickHome() {
        click(homeButton);
    }
}
