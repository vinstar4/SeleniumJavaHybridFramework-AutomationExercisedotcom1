package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.AccountCreatedPage;
import com.automationexercise.pages.AccountDeletedPage;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;
import com.automationexercise.pages.SignupPage;

/** Test Case 1: Register User */
public class TC01_RegisterUserTest extends BaseTest {

    @Test
    public void registerUser() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignupPage signupPage = new SignupPage(driver);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        AccountDeletedPage accountDeletedPage = new AccountDeletedPage(driver);

        // Steps 1-2: the browser is opened on the home page by BaseTest

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click on 'Signup / Login' button
        header.clickSignupLogin();

        // Step 5: Verify 'New User Signup!' is visible
        Assert.assertEquals(loginPage.getSignupHeading(), "New User Signup!");

        // Steps 6-7: Enter name and email address, click 'Signup' button
        loginPage.signup("John Doe", uniqueEmail("tc01"));

        // Step 8: Verify that 'ENTER ACCOUNT INFORMATION' is visible
        Assert.assertTrue(signupPage.isAccountInformationFormDisplayed(), "Account information form is not displayed.");

        // Step 9: Fill details: Title, Password, Date of birth
        signupPage.selectTitleMr();
        signupPage.enterPassword(TEST_PASSWORD);
        signupPage.selectDateOfBirth("10", "May", "1995");

        // Steps 10-11: Select checkboxes 'Sign up for our newsletter!' and 'Receive special offers from our partners!'
        signupPage.checkNewsletter();
        signupPage.checkSpecialOffers();

        // Step 12: Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
        signupPage.enterFirstName("John");
        signupPage.enterLastName("Doe");
        signupPage.enterCompany("ABC Pvt Ltd");
        signupPage.enterAddress("Street 1");
        signupPage.enterAddress2("Apartment 101");
        signupPage.selectCountry("India");
        signupPage.enterState("Maharashtra");
        signupPage.enterCity("Mumbai");
        signupPage.enterZipcode("400001");
        signupPage.enterMobileNumber("9876543210");

        // Step 13: Click 'Create Account' button
        signupPage.clickCreateAccount();

        // Step 14: Verify that 'ACCOUNT CREATED!' is visible
        Assert.assertTrue(accountCreatedPage.isAccountCreatedDisplayed(), "'ACCOUNT CREATED!' is not displayed.");

        // Step 15: Click 'Continue' button
        accountCreatedPage.clickContinue();

        // Step 16: Verify that 'Logged in as username' is visible
        Assert.assertTrue(header.isLoggedInAsDisplayed(), "'Logged in as' is not displayed.");

        // Step 17: Click 'Delete Account' button
        header.clickDeleteAccount();

        // Step 18: Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
        Assert.assertTrue(accountDeletedPage.isAccountDeletedDisplayed(), "'ACCOUNT DELETED!' is not displayed.");
        accountDeletedPage.clickContinue();
    }
}
