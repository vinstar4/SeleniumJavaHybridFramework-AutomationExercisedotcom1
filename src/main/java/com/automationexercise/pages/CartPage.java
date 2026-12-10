package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

/** The 'Shopping Cart' page. Rows are numbered from 1 in the order they appear in the cart. */
public class CartPage extends BasePage {

    private final By shoppingCartBreadcrumb = By.xpath("//li[@class='active' and text()='Shopping Cart']");
    private final By cartRows = By.xpath("//tr[contains(@id, 'product')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartPageDisplayed() {
        return isDisplayed(shoppingCartBreadcrumb);
    }

    public int getProductCount() {
        waitForVisible(cartRows);
        return driver.findElements(cartRows).size();
    }

    public String getProductName(int row) {
        return getText(cell(row, "cart_description", "//a"));
    }

    public int getPrice(int row) {
        return toNumber(getText(cell(row, "cart_price", "/p")));
    }

    public int getQuantity(int row) {
        return toNumber(getText(cell(row, "cart_quantity", "/button")));
    }

    public int getTotalPrice(int row) {
        return toNumber(getText(cell(row, "cart_total", "/p")));
    }

    private By cell(int row, String columnClass, String childPath) {
        return By.xpath("(//tr[contains(@id, 'product')])[" + row + "]"
                + "/td[@class='" + columnClass + "']" + childPath);
    }

    /** Converts text like "Rs. 500" to 500. */
    private int toNumber(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}
