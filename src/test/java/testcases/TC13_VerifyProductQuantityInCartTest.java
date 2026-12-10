package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.CartPage;
import pages.HomePage;
import pages.ProductDetailsPage;

public class TC13_VerifyProductQuantityInCartTest extends BaseClass {

    private static final int PRODUCT_ID = 1;
    private static final int QUANTITY = 4;

    @Test
    public void verifyProductQuantityInCart() {

        HomePage homePage = new HomePage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Step 1-2: Browser launched and URL opened in BaseClass

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not visible.");

        // Step 4: Click 'View Product' for any product on home page
        homePage.clickViewProduct(PRODUCT_ID);

        // Step 5: Verify product detail is opened
        Assert.assertTrue(productDetailsPage.isProductDetailsPageDisplayed(), "Product detail page is not opened.");
        String expectedProductName = productDetailsPage.getProductName();

        // Step 6: Increase quantity to 4
        productDetailsPage.setQuantity(QUANTITY);

        // Step 7: Click 'Add to cart' button
        productDetailsPage.clickAddToCart();

        // Step 8: Click 'View Cart' button
        productDetailsPage.clickViewCart();

        // Step 9: Verify that product is displayed in cart page with exact quantity
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page is not displayed.");
        Assert.assertEquals(cartPage.getCartRowCount(), 1, "Unexpected number of products in cart.");
        Assert.assertEquals(cartPage.getProductName(1), expectedProductName, "Product in cart does not match.");
        Assert.assertEquals(cartPage.getProductQuantity(1), QUANTITY, "Product quantity in cart is incorrect.");
    }
}
