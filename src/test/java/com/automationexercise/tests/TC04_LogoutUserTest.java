package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;

/** Test Case 4: Logout User */
public class TC04_LogoutUserTest extends BaseTest {

    @Test
    public void logoutUser() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // Setup: create an account to log in with, then log out
        String email = uniqueEmail("tc04");
        registerNewAccount("TC04 User", email, TEST_PASSWORD);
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

        // Step 9: Click 'Logout' button
        header.clickLogout();

        // Step 10: Verify that user is navigated to login page
        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "User is not on the login page after logout.");

        // Cleanup: delete the account created for this test
        loginAndDeleteAccount(email, TEST_PASSWORD);
    }
}
