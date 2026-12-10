package com.automationexercise.tests;

import java.nio.file.Path;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.ContactUsPage;
import com.automationexercise.pages.HomePage;

/** Test Case 6: Contact Us Form */
public class TC06_ContactUsFormTest extends BaseTest {

    private static final Path UPLOAD_FILE = Path.of("src", "test", "resources", "testdata", "upload-sample.txt");

    @Test
    public void submitContactUsForm() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        ContactUsPage contactUsPage = new ContactUsPage(driver);

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click on 'Contact Us' button
        header.clickContactUs();

        // Step 5: Verify 'GET IN TOUCH' is visible
        Assert.assertTrue(contactUsPage.isContactUsPageDisplayed(), "'GET IN TOUCH' is not displayed.");

        // Step 6: Enter name, email, subject and message
        contactUsPage.fillContactForm("John Doe", "john@test.com", "Automation Test",
                "This is a Selenium automation test.");

        // Step 7: Upload file
        contactUsPage.uploadFile(UPLOAD_FILE.toAbsolutePath().toString());

        // Step 8: Click 'Submit' button
        contactUsPage.clickSubmit();

        // Step 9: Click OK button on the confirmation alert
        contactUsPage.acceptAlert();

        // Step 10: Verify success message is visible
        Assert.assertEquals(contactUsPage.getSuccessMessage(),
                "Success! Your details have been submitted successfully.");

        // Step 11: Click 'Home' button and verify that landed to home page successfully
        contactUsPage.clickHome();
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed after clicking 'Home'.");
    }
}
