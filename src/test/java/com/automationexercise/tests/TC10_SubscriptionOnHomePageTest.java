package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Footer;
import com.automationexercise.pages.HomePage;

/** Test Case 10: Verify Subscription in home page */
public class TC10_SubscriptionOnHomePageTest extends BaseTest {

    @Test
    public void subscribeOnHomePage() {
        HomePage homePage = new HomePage(driver);
        Footer footer = new Footer(driver);

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Scroll down to footer
        footer.scrollToFooter();

        // Step 5: Verify text 'SUBSCRIPTION'
        Assert.assertTrue(footer.isSubscriptionHeadingDisplayed(), "'SUBSCRIPTION' is not displayed.");

        // Step 6: Enter email address in input and click arrow button
        footer.subscribe(uniqueEmail("tc10"));

        // Step 7: Verify success message 'You have been successfully subscribed!' is visible
        Assert.assertTrue(footer.isSubscriptionSuccessMessageDisplayed(), "Subscription success message is not displayed.");
    }
}
