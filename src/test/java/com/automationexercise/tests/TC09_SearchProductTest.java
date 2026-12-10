package com.automationexercise.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.ProductsPage;

/** Test Case 9: Search Product */
public class TC09_SearchProductTest extends BaseTest {

    private static final String SEARCH_TEXT = "Sleeveless";

    @Test
    public void searchProduct() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click on 'Products' button
        header.clickProducts();

        // Step 5: Verify user is navigated to ALL PRODUCTS page successfully
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page is not displayed.");

        // Step 6: Enter product name in search input and click search button
        productsPage.searchProduct(SEARCH_TEXT);

        // Step 7: Verify 'SEARCHED PRODUCTS' is visible
        Assert.assertTrue(productsPage.isSearchedProductsHeadingDisplayed(), "'SEARCHED PRODUCTS' is not displayed.");

        // Step 8: Verify all the products related to search are visible
        List<String> productNames = productsPage.getProductNames();
        Assert.assertFalse(productNames.isEmpty(), "No products found for '" + SEARCH_TEXT + "'.");
        for (String productName : productNames) {
            Assert.assertTrue(productName.toLowerCase().contains(SEARCH_TEXT.toLowerCase()),
                    "Product '" + productName + "' does not match search text '" + SEARCH_TEXT + "'.");
        }
    }
}
