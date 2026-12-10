package com.automationexercise.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.automationexercise.core.Config;
import com.automationexercise.core.DriverFactory;
import com.automationexercise.utils.ScreenshotUtil;
import com.aventstack.chaintest.plugins.ChainTestListener;

/** Adds test results and screenshots to the ChainTest report (reports/chaintest/Index.html). */
public class ReportListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        attachScreenshotIfEnabled("screenshotOnSuccess", result);
        ChainTestListener.log("PASSED: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        attachScreenshotIfEnabled("screenshotOnFailure", result);
        ChainTestListener.log("FAILED: " + result.getName());
        ChainTestListener.log("Reason: " + result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        attachScreenshotIfEnabled("screenshotOnSkip", result);
        ChainTestListener.log("SKIPPED: " + result.getName());
    }

    private void attachScreenshotIfEnabled(String setting, ITestResult result) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null && Config.getBoolean(setting)) {
            ChainTestListener.embed(ScreenshotUtil.capture(driver, result.getName()), "image/png");
        }
    }
}
