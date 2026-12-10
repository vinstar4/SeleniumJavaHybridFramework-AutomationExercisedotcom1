package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Footer;
import com.automationexercise.components.Header;
import com.automationexercise.pages.CartPage;
import com.automationexercise.pages.HomePage;

/** Test Case 11: Verify Subscription in Cart page */
public class TC11_SubscriptionOnCartPageTest extends BaseTest {

    @Test
    public void subscribeOnCartPage() {
        Header header = new Header(driver);
        Footer footer = new Footer(driver);
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click 'Cart' button
        header.clickCart();
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page is not displayed.");

        // Step 5: Scroll down to footer
        footer.scrollToFooter();

        // Step 6: Verify text 'SUBSCRIPTION'
        Assert.assertTrue(footer.isSubscriptionHeadingDisplayed(), "'SUBSCRIPTION' is not displayed.");

        // Step 7: Enter email address in input and click arrow button
        footer.subscribe(uniqueEmail("tc11"));

        // Step 8: Verify success message 'You have been successfully subscribed!' is visible
        Assert.assertTrue(footer.isSubscriptionSuccessMessageDisplayed(), "Subscription success message is not displayed.");
    }
}
