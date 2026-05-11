package com.framework.base;

import com.framework.config.ConfigReader;
import com.framework.utils.ReportManager;
import com.framework.utils.TestUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * BaseTest – all test classes extend this.
 *
 * Hooks:
 *   @BeforeSuite   → init dual reports
 *   @BeforeMethod  → launch browser, navigate to app URL, reset screenshot counter
 *   @AfterMethod   → capture final screenshot, log to correct report, quit driver
 *   @AfterSuite    → flush reports to disk
 */
public class BaseTest {

    protected static final Logger       log    = LogManager.getLogger(BaseTest.class);
    protected static final ConfigReader config = ConfigReader.getInstance();

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }

    // ─────────────────────────────────────────────────────────
    @BeforeSuite(alwaysRun = true)
    public void suiteSetup() {
        log.info("===== SUITE START =====");
        ReportManager.init();
    }

    @AfterSuite(alwaysRun = true)
    public void suiteTeardown() {
        ReportManager.flush();
        log.info("===== SUITE END =====");
    }

    // ─────────────────────────────────────────────────────────
    @BeforeMethod(alwaysRun = true)
    public void setUp(java.lang.reflect.Method method) {
        String tcName = method.getName();
        log.info("----- START: {} -----", tcName);

        TestUtils.resetStepCounter();
        ReportManager.startTest(tcName);

        DriverManager.initDriver();
        driver().get(config.getUrl());
        log.info("URL: {}", config.getUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        String tcName = result.getMethod().getMethodName();
        boolean passed = (result.getStatus() == ITestResult.SUCCESS);

        // capture final screenshot → saved under PASS/ or FAIL/ folder
        String finalShot = TestUtils.captureOnResult(driver(), tcName, passed);

        if (!passed) {
            Throwable t = result.getThrowable();
            log.error("FAIL: {} | {}", tcName, t != null ? t.getMessage() : "unknown");
        }

        ReportManager.endTest(passed, finalShot);
        DriverManager.quitDriver();
        log.info("----- END: {} | {} -----", tcName, passed ? "PASS" : "FAIL");
    }
}
