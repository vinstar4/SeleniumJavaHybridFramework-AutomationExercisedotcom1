package com.automationexercise.pages;

import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

public class TestCasesPage extends BasePage {

    public TestCasesPage(WebDriver driver) {
        super(driver);
    }

    public boolean isTestCasesPageDisplayed() {
        return isCurrentUrlEndingWith("/test_cases");
    }
}
