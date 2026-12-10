package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automationexercise.core.BasePage;

/** The 'Enter Account Information' form shown after clicking 'Signup'. */
public class SignupPage extends BasePage {

    // Account information
    private final By accountInformationHeading = By.xpath("//b[text()='Enter Account Information']");
    private final By titleMrRadio = By.id("id_gender1");
    private final By passwordInput = By.cssSelector("input[data-qa='password']");
    private final By daySelect = By.id("days");
    private final By monthSelect = By.id("months");
    private final By yearSelect = By.id("years");
    private final By newsletterCheckbox = By.id("newsletter");
    private final By specialOffersCheckbox = By.id("optin");

    // Address information
    private final By firstNameInput = By.cssSelector("input[data-qa='first_name']");
    private final By lastNameInput = By.cssSelector("input[data-qa='last_name']");
    private final By companyInput = By.cssSelector("input[data-qa='company']");
    private final By addressInput = By.cssSelector("input[data-qa='address']");
    private final By address2Input = By.cssSelector("input[data-qa='address2']");
    private final By countrySelect = By.cssSelector("select[data-qa='country']");
    private final By stateInput = By.cssSelector("input[data-qa='state']");
    private final By cityInput = By.cssSelector("input[data-qa='city']");
    private final By zipcodeInput = By.cssSelector("input[data-qa='zipcode']");
    private final By mobileNumberInput = By.cssSelector("input[data-qa='mobile_number']");

    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountInformationFormDisplayed() {
        return isDisplayed(accountInformationHeading);
    }

    // Account information

    public void selectTitleMr() {
        click(titleMrRadio);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    /** Example: selectDateOfBirth("10", "May", "1995") */
    public void selectDateOfBirth(String day, String month, String year) {
        selectByVisibleText(daySelect, day);
        selectByVisibleText(monthSelect, month);
        selectByVisibleText(yearSelect, year);
    }

    public void checkNewsletter() {
        click(newsletterCheckbox);
    }

    public void checkSpecialOffers() {
        click(specialOffersCheckbox);
    }

    // Address information

    public void enterFirstName(String firstName) {
        type(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {
        type(lastNameInput, lastName);
    }

    public void enterCompany(String company) {
        type(companyInput, company);
    }

    public void enterAddress(String address) {
        type(addressInput, address);
    }

    public void enterAddress2(String address2) {
        type(address2Input, address2);
    }

    public void selectCountry(String country) {
        selectByVisibleText(countrySelect, country);
    }

    public void enterState(String state) {
        type(stateInput, state);
    }

    public void enterCity(String city) {
        type(cityInput, city);
    }

    public void enterZipcode(String zipcode) {
        type(zipcodeInput, zipcode);
    }

    public void enterMobileNumber(String mobileNumber) {
        type(mobileNumberInput, mobileNumber);
    }

    public void clickCreateAccount() {
        click(createAccountButton);
    }
}
