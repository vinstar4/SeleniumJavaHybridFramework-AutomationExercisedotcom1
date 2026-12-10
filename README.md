# Automation Exercise - Selenium Test Framework

UI tests for [automationexercise.com](https://automationexercise.com) written in **Java 21**, **Selenium 4**, **TestNG** and **Maven**, using the **Page Object Model**.

Extended from: https://github.com/vinstar4/JavaSeleniumHybridFramework

---

## Project structure

```
src/main/java/com/automationexercise/
    core/         DriverFactory (starts/stops the browser), BasePage (shared actions), Config (reads settings)
    pages/        One class per page: HomePage, LoginPage, SignupPage, ProductsPage, CartPage, ...
    components/   Parts shown on every page: Header (top menu), Footer (subscription form)
    utils/        AdBlocker (keeps Google ads out of the way), ScreenshotUtil

src/test/java/com/automationexercise/
    base/         BaseTest - opens/closes the browser; account setup and cleanup helpers
    listeners/    ReportListener - adds screenshots and logs to the report
    tests/        TC01_... to TC13_... - one class per Automation Exercise test case

src/test/resources/
    config.properties     All settings (browser, timeouts, ad blocking, screenshots)
    chaintest.properties  Report settings
    testdata/             Files used by tests (e.g. upload for TC06)

testng.xml        The list of tests that `mvn test` runs
reports/          Generated: HTML report and screenshots (not committed)
```

## How a test reads

Every test follows the steps of the matching test case on the website, with one comment per step:

```java
// Step 4: Click on 'Signup / Login' button
header.clickSignupLogin();

// Step 5: Verify 'Login to your account' is visible
Assert.assertEquals(loginPage.getLoginHeading(), "Login to your account");
```

Tests that need an account (TC02, TC04, TC05) create a fresh one first and delete it afterwards, so they never depend on existing data on the website.

## Running the tests

```bash
mvn clean test                                  # all tests in testng.xml
mvn test -Dtest=TC13_ProductQuantityInCartTest  # a single test
mvn test -Dbrowser=firefox -Dheadless=true      # override any setting from config.properties
```

The report is written to `reports/chaintest/Index.html`.

## Settings (`src/test/resources/config.properties`)

| Setting | Meaning |
|---|---|
| `baseUrl` | Website under test |
| `browser` | `chrome`, `edge`, `firefox` or `brave` |
| `headless` | Run without a visible browser window |
| `pageLoadTimeout`, `implicitWait`, `explicitWait` | Timeouts in seconds |
| `blockAds` | Block Google ad requests |
| `firefoxAdBlockerXpi` | Path to an ad-blocker add-on for Firefox (see below) |
| `screenshotOnFailure` / `OnSuccess` / `OnSkip` | Attach a screenshot to the report |

## Handling ads

The website shows many Google ads that can cover buttons. `AdBlocker` handles them in two layers:

1. **Stop ads from loading** - Chrome and Edge block Google ad domains automatically. Brave blocks them by itself. For Firefox, download the uBlock Origin `.xpi` file to `drivers/ublock_origin.xpi`.
2. **Clean up the rest** - before every click, type or hover, `BasePage` removes ad elements and closes full-screen "vignette" ads. If an ad still covers an element, the click falls back to a JavaScript click.

## Adding a new test

1. Add any missing locators and actions to the page class in `pages/` (or `components/` for header/footer).
2. Create `tests/TCxx_WhatItTestsTest.java` extending `BaseTest`, with one comment per test-case step.
3. Add the class to `testng.xml`.

## Test cases implemented

| # | Test |
|---|---|
| 1 | Register User |
| 2 | Login User with correct email and password |
| 3 | Login User with incorrect email and password |
| 4 | Logout User |
| 5 | Register User with existing email |
| 6 | Contact Us Form |
| 7 | Verify Test Cases Page |
| 8 | Verify All Products and product detail page |
| 9 | Search Product |
| 10 | Verify Subscription in home page |
| 11 | Verify Subscription in Cart page |
| 12 | Add Products in Cart |
| 13 | Verify Product quantity in Cart |
