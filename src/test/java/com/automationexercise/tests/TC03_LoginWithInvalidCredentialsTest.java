package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;

/** Test Case 3: Login User with incorrect email and password */
public class TC03_LoginWithInvalidCredentialsTest extends BaseTest {

    @Test
    public void loginWithInvalidCredentials() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click on 'Signup / Login' button
        header.clickSignupLogin();

        // Step 5: Verify 'Login to your account' is visible
        Assert.assertEquals(loginPage.getLoginHeading(), "Login to your account");

        // Steps 6-7: Enter incorrect email address and password, click 'login' button
        loginPage.login(uniqueEmail("not_registered"), "wrongpassword");

        // Step 8: Verify error 'Your email or password is incorrect!' is visible
        Assert.assertEquals(loginPage.getLoginErrorMessage(), "Your email or password is incorrect!");
    }
}
