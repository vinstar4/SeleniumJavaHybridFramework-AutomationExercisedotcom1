package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

public class HomePage extends BasePage {

    private final By featuresItemsHeading = By.xpath("//h2[text()='Features Items']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomePageDisplayed() {
        return isDisplayed(featuresItemsHeading);
    }

    /** Clicks 'View Product' for the product with the given id (1, 2, 3...). */
    public void clickViewProduct(int productId) {
        click(By.cssSelector("a[href='/product_details/" + productId + "']"));
    }
}
