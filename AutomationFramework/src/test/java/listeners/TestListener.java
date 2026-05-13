package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    /*
     * =========================================
     * TEST FAILURE
     * =========================================
     */

    @Override
    public void onTestFailure(
            ITestResult result) {

    	String testCaseName =
    	        ScreenshotUtils.getTestCaseNo();

        ScreenshotUtils.captureFailScreenshot(

                BaseTest.driver,

                testCaseName,

                "Failed_Test");
    }

    /*
     * =========================================
     * TEST START
     * =========================================
     */

    @Override
    public void onTestStart(
            ITestResult result) {

        System.out.println(
                "STARTED : "
                + result.getName());
    }

    /*
     * =========================================
     * TEST SUCCESS
     * =========================================
     */

    @Override
    public void onTestSuccess(
            ITestResult result) {

        System.out.println(
                "PASSED : "
                + result.getName());
    }

    /*
     * =========================================
     * TEST SKIPPED
     * =========================================
     */

    @Override
    public void onTestSkipped(
            ITestResult result) {

        System.out.println(
                "SKIPPED : "
                + result.getName());
    }

    /*
     * =========================================
     * SUITE START
     * =========================================
     */

    @Override
    public void onStart(
            ITestContext context) {

        System.out.println(
                "TEST EXECUTION STARTED");
    }

    /*
     * =========================================
     * SUITE FINISH
     * =========================================
     */

    @Override
    public void onFinish(
            ITestContext context) {

        System.out.println(
                "TEST EXECUTION COMPLETED");
    }
}