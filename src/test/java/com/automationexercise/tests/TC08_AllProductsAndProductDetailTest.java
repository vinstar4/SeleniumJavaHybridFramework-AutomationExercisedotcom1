package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.components.Header;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.ProductDetailsPage;
import com.automationexercise.pages.ProductsPage;

/** Test Case 8: Verify All Products and product detail page */
public class TC08_AllProductsAndProductDetailTest extends BaseTest {

    @Test
    public void viewAllProductsAndProductDetail() {
        Header header = new Header(driver);
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);

        // Step 3: Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed.");

        // Step 4: Click on 'Products' button
        header.clickProducts();

        // Step 5: Verify user is navigated to ALL PRODUCTS page successfully
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page is not displayed.");

        // Step 6: The products list is visible
        Assert.assertTrue(productsPage.isProductsListDisplayed(), "Products list is not displayed.");

        // Step 7: Click on 'View Product' of first product
        productsPage.clickViewProduct(1);

        // Step 8: User is landed to product detail page
        Assert.assertTrue(productDetailsPage.isProductDetailsPageDisplayed(), "Product detail page is not displayed.");

        // Step 9: Verify that details are visible: product name, category, price, availability, condition, brand
        Assert.assertTrue(productDetailsPage.isProductNameDisplayed(), "Product name is not displayed.");
        Assert.assertTrue(productDetailsPage.isCategoryDisplayed(), "Category is not displayed.");
        Assert.assertTrue(productDetailsPage.isPriceDisplayed(), "Price is not displayed.");
        Assert.assertTrue(productDetailsPage.isAvailabilityDisplayed(), "Availability is not displayed.");
        Assert.assertTrue(productDetailsPage.isConditionDisplayed(), "Condition is not displayed.");
        Assert.assertTrue(productDetailsPage.isBrandDisplayed(), "Brand is not displayed.");
    }
}
