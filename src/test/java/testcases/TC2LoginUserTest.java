package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.AccountCreatedPage;
import pages.AccountDeletedPage;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;

public class TC2LoginUserTest extends BaseClass {

    @Test
    public void verifyLoginUserWithCorrectEmailAndPassword() {

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AccountDeletedPage accountDeletedPage = new AccountDeletedPage(driver);

        // Precondition: create a fresh account so the test does not depend on (or delete) a shared one
        String email = "tc2user" + System.currentTimeMillis() + "@mail.com";
        String password = "Password123";
        createAccountAndLogout(homePage, loginPage, email, password);

        // Step 3: Verify that home page is visible successfully
        homePage.clickHome();
        Assert.assertTrue(homePage.isHomePageDisplayed(),
                "Home page is not displayed.");

        // Step 4: Click on 'Signup / Login' button
        homePage.clickSignupLogin();

        // Step 5: Verify 'Login to your account' is visible
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page is not displayed.");
        Assert.assertEquals(loginPage.getLoginHeading(), "Login to your account");

        // Step 6-7: Enter correct email and password, click 'login'
        loginPage.enterLoginEmail(email);
        loginPage.enterLoginPassword(password);
        loginPage.clickLoginButton();

        // Step 8: Verify that 'Logged in as username' is visible
        Assert.assertTrue(homePage.isLoggedInAsDisplayed(),
                "User is not logged in.");

        // Step 9: Click 'Delete Account' button
        homePage.clickDeleteAccount();

        // Step 10: Verify that 'ACCOUNT DELETED!' is visible
        Assert.assertTrue(accountDeletedPage.isAccountDeletedDisplayed(),
                "Account was not deleted successfully.");
    }

    private void createAccountAndLogout(HomePage homePage, LoginPage loginPage, String email, String password) {

        homePage.clickSignupLogin();
        loginPage.signup("TC2 User", email);

        SignupPage signupPage = new SignupPage(driver);
        Assert.assertTrue(signupPage.isSignupPageDisplayed(), "Signup page is not displayed.");
        signupPage.createAccount(password, "10", "May", "1995", "TC2", "User", "ABC Pvt Ltd",
                "Street 1", "Apartment 101", "India", "Maharashtra", "Mumbai", "400001", "9876543210");

        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        Assert.assertTrue(accountCreatedPage.isAccountCreatedDisplayed(), "Account was not created.");
        accountCreatedPage.clickContinue();

        Assert.assertTrue(homePage.isLoggedInAsDisplayed(), "User is not logged in after signup.");
        homePage.clickLogout();
    }
}
