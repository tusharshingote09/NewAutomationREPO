package listeners;

import org.testng.ITestListener;

import org.testng.ITestResult;

import utilities.ScreenshotUtils;

public class TestListener
        implements ITestListener {

    /*
     * =========================================
     * TEST FAILURE
     * =========================================
     */

    @Override
    public void onTestFailure(
            ITestResult result) {

        ScreenshotUtils.captureStepScreenshot();

        ScreenshotUtils.moveToFailFolder();
    }

    /*
     * =========================================
     * TEST SUCCESS
     * =========================================
     */

    @Override
    public void onTestSuccess(
            ITestResult result) {

        if(utilities.StepManager
                .currentTempScreenshotPath != null) {

            ScreenshotUtils.moveToPassFolder();
        }
    }
}