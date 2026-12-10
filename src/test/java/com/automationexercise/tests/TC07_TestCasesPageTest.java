package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.TestCasesPage;

/** Test Case 7: Verify Test Cases Page */
public class TC07_TestCasesPageTest extends BaseTest {

    @Test
    public void openTestCasesPage() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        TestCasesPage testCasesPage = new TestCasesPage(driver);

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click on 'Test Cases' button
        header.clickTestCases();

        // Step 5: Verify user is navigated to test cases page successfully
        Assert.assertTrue(testCasesPage.isTestCasesPageDisplayed(), "Test Cases page is not displayed.");
    }
}
