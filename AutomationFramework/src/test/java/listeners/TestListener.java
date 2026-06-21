package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import riverManager; // Make sure this import matches your project structure
import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("STARTED : " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASSED : " + result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("SKIPPED : " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("TEST EXECUTION STARTED");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("TEST EXECUTION COMPLETED");
    }
}