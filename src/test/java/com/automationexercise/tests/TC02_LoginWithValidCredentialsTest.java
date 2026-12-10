package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.AccountDeletedPage;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;

/** Test Case 2: Login User with correct email and password */
public class TC02_LoginWithValidCredentialsTest extends BaseTest {

    @Test
    public void loginWithValidCredentials() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AccountDeletedPage accountDeletedPage = new AccountDeletedPage(driver);

        // Setup: create an account to log in with, then log out
        String email = uniqueEmail("tc02");
        registerNewAccount("TC02 User", email, TEST_PASSWORD);
        header.clickLogout();
        header.clickHome();

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click on 'Signup / Login' button
        header.clickSignupLogin();

        // Step 5: Verify 'Login to your account' is visible
        Assert.assertEquals(loginPage.getLoginHeading(), "Login to your account");

        // Steps 6-7: Enter correct email address and password, click 'login' button
        loginPage.login(email, TEST_PASSWORD);

        // Step 8: Verify that 'Logged in as username' is visible
        Assert.assertTrue(header.isLoggedInAsDisplayed(), "'Logged in as' is not displayed.");

        // Step 9: Click 'Delete Account' button
        header.clickDeleteAccount();

        // Step 10: Verify that 'ACCOUNT DELETED!' is visible
        Assert.assertTrue(accountDeletedPage.isAccountDeletedDisplayed(), "'ACCOUNT DELETED!' is not displayed.");
    }
}
