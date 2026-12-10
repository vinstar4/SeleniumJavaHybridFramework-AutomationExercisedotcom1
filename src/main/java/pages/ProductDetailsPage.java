package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class ProductDetailsPage extends BasePage {

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    // Main container
    private final By productInformation =
            By.cssSelector(".product-information");

    // Product details
    private final By productName =
            By.cssSelector(".product-information h2");

    private final By category =
            By.xpath("//div[@class='product-information']/p[contains(text(),'Category')]");

    private final By price =
            By.cssSelector(".product-information span span");

    private final By availability =
            By.xpath("//p[b[text()='Availability:']]");

    private final By condition =
            By.xpath("//p[b[text()='Condition:']]");

    private final By brand =
            By.xpath("//p[b[text()='Brand:']]");

    private final By quantityInput =
            By.id("quantity");

    private final By addToCartButton =
            By.cssSelector(".product-information button.cart");

    private final By viewCartLink =
            By.xpath("//div[@id='cartModal']//u[text()='View Cart']");

    // Actions

    public String getProductName() {
        return waitForVisible(productName).getText().trim();
    }

    public void setQuantity(int quantity) {
        type(quantityInput, String.valueOf(quantity));
    }

    public void clickAddToCart() {
        click(addToCartButton);
    }

    public void clickViewCart() {
        click(viewCartLink);
    }

    // Validation

    public boolean isProductDetailsPageDisplayed() {
        return isDisplayed(productInformation);
    }

    public boolean isProductNameDisplayed() {
        return isDisplayed(productName);
    }

    public boolean isCategoryDisplayed() {
        return isDisplayed(category);
    }

    public boolean isPriceDisplayed() {
        return isDisplayed(price);
    }

    public boolean isAvailabilityDisplayed() {
        return isDisplayed(availability);
    }

    public boolean isConditionDisplayed() {
        return isDisplayed(condition);
    }

    public boolean isBrandDisplayed() {
        return isDisplayed(brand);
    }
}