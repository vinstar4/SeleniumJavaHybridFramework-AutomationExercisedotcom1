package com.automationexercise.base;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.automationexercise.components.Header;
import com.automationexercise.core.DriverFactory;
import com.automationexercise.pages.AccountCreatedPage;
import com.automationexercise.pages.AccountDeletedPage;
import com.automationexercise.pages.LoginPage;
import com.automationexercise.pages.SignupPage;

/**
 * Parent of every test class: opens the browser on the home page before the tests in a class run,
 * and closes it afterwards. Also holds account helpers used as setup / cleanup by several tests.
 */
public abstract class BaseTest {

    protected static final String TEST_PASSWORD = "Password123";

    protected WebDriver driver;

    @BeforeClass
    public void openBrowser() {
        driver = DriverFactory.startBrowser();
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        DriverFactory.quitBrowser();
    }

    /** Returns an email address that has never been registered, e.g. tc02_1765432100000@mail.com */
    protected String uniqueEmail(String prefix) {
        return prefix + "_" + System.currentTimeMillis() + "@mail.com";
    }

    /** Test setup: registers a new account through the UI. The user is left logged in. */
    protected void registerNewAccount(String name, String email, String password) {
        new Header(driver).clickSignupLogin();
        new LoginPage(driver).signup(name, email);

        SignupPage signupPage = new SignupPage(driver);
        Assert.assertTrue(signupPage.isAccountInformationFormDisplayed(), "Account information form is not displayed.");
        signupPage.selectTitleMr();
        signupPage.enterPassword(password);
        signupPage.selectDateOfBirth("10", "May", "1995");
        signupPage.enterFirstName("Test");
        signupPage.enterLastName("User");
        signupPage.enterAddress("Street 1");
        signupPage.selectCountry("India");
        signupPage.enterState("Maharashtra");
        signupPage.enterCity("Mumbai");
        signupPage.enterZipcode("400001");
        signupPage.enterMobileNumber("9876543210");
        signupPage.clickCreateAccount();

        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        Assert.assertTrue(accountCreatedPage.isAccountCreatedDisplayed(), "Account was not created.");
        accountCreatedPage.clickContinue();
    }

    /** Test cleanup: logs in with the given account and deletes it. */
    protected void loginAndDeleteAccount(String email, String password) {
        Header header = new Header(driver);
        header.clickSignupLogin();
        new LoginPage(driver).login(email, password);
        header.clickDeleteAccount();
        Assert.assertTrue(new AccountDeletedPage(driver).isAccountDeletedDisplayed(), "Cleanup: account was not deleted.");
    }
}
