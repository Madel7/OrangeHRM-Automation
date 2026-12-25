package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.BaseTest;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        Object testInstance = result.getInstance();

        if (testInstance instanceof BaseTest) {

            BaseTest baseTest = (BaseTest) testInstance;

            WebDriver driver = baseTest.driver;

            String testName = result.getMethod().getMethodName();

            ScreenshotUtils.takeScreenshot(driver, testName);
        }
    }
}