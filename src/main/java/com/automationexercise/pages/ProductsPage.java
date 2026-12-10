package com.automationexercise.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automationexercise.core.BasePage;

public class ProductsPage extends BasePage {

    private final By productsGrid = By.cssSelector(".features_items");
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By searchedProductsHeading = By.xpath("//h2[text()='Searched Products']");
    private final By productNames = By.cssSelector(".features_items .productinfo p");
    private final By continueShoppingButton = By.xpath("//div[@id='cartModal']//button[text()='Continue Shopping']");
    private final By viewCartLink = By.xpath("//div[@id='cartModal']//u[text()='View Cart']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductsPageDisplayed() {
        return isCurrentUrlEndingWith("/products");
    }

    public boolean isProductsListDisplayed() {
        return isDisplayed(productsGrid);
    }

    /** Clicks 'View Product' for the product with the given id (1, 2, 3...). */
    public void clickViewProduct(int productId) {
        click(By.cssSelector(".features_items a[href='/product_details/" + productId + "']"));
    }

    public void searchProduct(String productName) {
        type(searchInput, productName);
        click(searchButton);
    }

    public boolean isSearchedProductsHeadingDisplayed() {
        return isDisplayed(searchedProductsHeading);
    }

    public List<String> getProductNames() {
        waitForVisible(productNames);
        return driver.findElements(productNames).stream().map(WebElement::getText).toList();
    }

    /** Hovers over the product at the given position in the grid (1 = first) and clicks 'Add to cart'. */
    public void addProductToCart(int position) {
        String product = "(//div[@class='features_items']//div[@class='single-products'])[" + position + "]";
        hover(By.xpath(product));
        click(By.xpath(product + "//div[@class='product-overlay']//a[contains(@class, 'add-to-cart')]"));
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }

    public void clickViewCart() {
        click(viewCartLink);
    }
}
