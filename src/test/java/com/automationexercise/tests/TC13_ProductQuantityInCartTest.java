package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.CartPage;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.ProductDetailsPage;

/** Test Case 13: Verify Product quantity in Cart */
public class TC13_ProductQuantityInCartTest extends BaseTest {

    private static final int PRODUCT_ID = 1;
    private static final int QUANTITY = 4;

    @Test
    public void productQuantityInCart() {
        HomePage homePage = new HomePage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click 'View Product' for any product on home page
        homePage.clickViewProduct(PRODUCT_ID);

        // Step 5: Verify product detail is opened
        Assert.assertTrue(productDetailsPage.isProductDetailsPageDisplayed(), "Product detail page is not displayed.");
        String productName = productDetailsPage.getProductName();

        // Step 6: Increase quantity to 4
        productDetailsPage.setQuantity(QUANTITY);

        // Step 7: Click 'Add to cart' button
        productDetailsPage.clickAddToCart();

        // Step 8: Click 'View Cart' button
        productDetailsPage.clickViewCart();

        // Step 9: Verify that product is displayed in cart page with exact quantity
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page is not displayed.");
        Assert.assertEquals(cartPage.getProductCount(), 1, "Number of products in cart is wrong.");
        Assert.assertEquals(cartPage.getProductName(1), productName, "Wrong product in cart.");
        Assert.assertEquals(cartPage.getQuantity(1), QUANTITY, "Quantity in cart is wrong.");
    }
}
