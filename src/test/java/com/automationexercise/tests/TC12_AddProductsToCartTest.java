package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.CartPage;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.ProductsPage;

/** Test Case 12: Add Products in Cart */
public class TC12_AddProductsToCartTest extends BaseTest {

    @Test
    public void addProductsToCart() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click 'Products' button
        header.clickProducts();

        // Step 5: Hover over first product and click 'Add to cart'
        productsPage.addProductToCart(1);

        // Step 6: Click 'Continue Shopping' button
        productsPage.clickContinueShopping();

        // Step 7: Hover over second product and click 'Add to cart'
        productsPage.addProductToCart(2);

        // Step 8: Click 'View Cart' button
        productsPage.clickViewCart();

        // Step 9: Verify both products are added to Cart
        Assert.assertEquals(cartPage.getProductCount(), 2, "Number of products in cart is wrong.");

        // Step 10: Verify their prices, quantity and total price
        for (int row = 1; row <= 2; row++) {
            int price = cartPage.getPrice(row);
            int quantity = cartPage.getQuantity(row);
            Assert.assertTrue(price > 0, "Price is missing in row " + row);
            Assert.assertEquals(quantity, 1, "Quantity is wrong in row " + row);
            Assert.assertEquals(cartPage.getTotalPrice(row), price * quantity, "Total price is wrong in row " + row);
        }
    }
}
