package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;

/** Test Case 5: Register User with existing email */
public class TC05_RegisterWithExistingEmailTest extends BaseTest {

    @Test
    public void registerWithExistingEmail() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // Setup: create an account so its email is already registered, then log out
        String existingEmail = uniqueEmail("tc05");
        registerNewAccount("TC05 User", existingEmail, TEST_PASSWORD);
        header.clickLogout();
        header.clickHome();

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click on 'Signup / Login' button
        header.clickSignupLogin();

        // Step 5: Verify 'New User Signup!' is visible
        Assert.assertEquals(loginPage.getSignupHeading(), "New User Signup!");

        // Steps 6-7: Enter name and already registered email address, click 'Signup' button
        loginPage.signup("TC05 User", existingEmail);

        // Step 8: Verify error 'Email Address already exist!' is visible
        Assert.assertEquals(loginPage.getSignupErrorMessage(), "Email Address already exist!");

        // Cleanup: delete the account created for this test
        loginAndDeleteAccount(existingEmail, TEST_PASSWORD);
    }
}
