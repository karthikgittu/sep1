package jeeproject;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;

public class TestListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        Object testClass = result.getInstance();
        WebDriver driver = ((jor) testClass).getDriver();
        ScreenshotUtil.takeScreenshot(driver, result.getName() + "_PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Object testClass = result.getInstance();
        WebDriver driver = ((jor) testClass).getDriver();
        ScreenshotUtil.takeScreenshot(driver, result.getName() + "_FAILED");
    }

    // Optional: override other ITestListener methods if needed
}
