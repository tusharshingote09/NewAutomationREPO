package com.framework.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;

/**
 * ReportManager
 * ─────────────────────────────────────────────────────────────────────────────
 * Creates TWO separate Extent HTML reports per run, both placed inside the
 * timestamped run folder:
 *
 *   reports/<timestamp>/
 *   ├── PASS/   (folder with passing TC screenshots)
 *   ├── FAIL/   (folder with failing TC screenshots)
 *   ├── PASS_Report.html   ← only passing tests logged here
 *   └── FAIL_Report.html   ← only failing tests logged here
 *
 * Usage (called from BaseTest hooks):
 *   ReportManager.init()                  → @BeforeSuite
 *   ReportManager.startTest(name)         → @BeforeMethod
 *   ReportManager.logStep(msg, imgPath)   → after each test step
 *   ReportManager.endTest(passed, img)    → @AfterMethod
 *   ReportManager.flush()                 → @AfterSuite
 */
public class ReportManager {

    private static final Logger log = LogManager.getLogger(ReportManager.class);

    // Two separate report instances
    private static ExtentReports passReport;
    private static ExtentReports failReport;

    // ThreadLocal so parallel tests don't collide
    private static final ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();
    private static final ThreadLocal<Boolean>    isPassing   = new ThreadLocal<>();

    private ReportManager() {}

    // ── @BeforeSuite ──────────────────────────────────────────────────────────
    public static synchronized void init() {
        String root = TestUtils.getReportRoot();
        new File(root).mkdirs();

        passReport = buildReport(root + File.separator + "PASS_Report.html",
                                 "PASS – Test Execution Report", Theme.STANDARD);
        failReport = buildReport(root + File.separator + "FAIL_Report.html",
                                 "FAIL – Test Execution Report", Theme.DARK);

        log.info("Reports initialised under: {}", root);
    }

    private static ExtentReports buildReport(String path, String name, Theme theme) {
        ExtentSparkReporter spark = new ExtentSparkReporter(path);
        spark.config().setDocumentTitle(name);
        spark.config().setReportName(name);
        spark.config().setTheme(theme);
        spark.config().setEncoding("UTF-8");
        spark.config().setTimeStampFormat("dd-MMM-yyyy HH:mm:ss");

        ExtentReports report = new ExtentReports();
        report.attachReporter(spark);
        return report;
    }

    // ── @BeforeMethod ─────────────────────────────────────────────────────────
    /**
     * Creates a test node in BOTH reports (we don't know yet if it will pass/fail).
     * The node in the irrelevant report will remain empty and is harmless.
     */
    public static void startTest(String tcName) {
        // We create in BOTH; we only log into the correct one per result
        // To keep reports clean we use a deferred approach:
        // nothing is written until the first logStep / endTest call.
        currentTest.set(null);
        isPassing.set(true); // assume pass until proven otherwise
        log.info("Test started: {}", tcName);

        // Store TC name so the first log call can create the node lazily
        tcNameThread.set(tcName);
    }

    private static final ThreadLocal<String>    tcNameThread = new ThreadLocal<>();
    private static final ThreadLocal<ExtentTest> passNode    = new ThreadLocal<>();
    private static final ThreadLocal<ExtentTest> failNode    = new ThreadLocal<>();

    // ── Step logging ──────────────────────────────────────────────────────────
    /**
     * Log a step with an optional screenshot path.
     * Call this after every meaningful action in a test method.
     *
     * @param message      description of the step
     * @param screenshotPath  absolute path returned by TestUtils.captureStep(...)
     */
    public static void logStep(String message, String screenshotPath) {
        ensureNodes();
        log(passNode.get(), message, screenshotPath);
        log(failNode.get(), message, screenshotPath);
    }

    /** Log a step without a screenshot. */
    public static void logStep(String message) {
        logStep(message, null);
    }

    // ── @AfterMethod ──────────────────────────────────────────────────────────
    /**
     * Marks the test as PASS or FAIL in the correct report.
     * The node in the OTHER report is removed from output by not calling pass/fail on it.
     *
     * @param passed          true = success, false = failure
     * @param screenshotPath  final screenshot path (can be null)
     */
    public static void endTest(boolean passed, String screenshotPath) {
        ensureNodes();

        if (passed) {
            logWithScreenshot(passNode.get(), "PASS", screenshotPath, true);
            // remove the fail node from the fail report cleanly
            failReport.removeTest(failNode.get());
        } else {
            logWithScreenshot(failNode.get(), "FAIL", screenshotPath, false);
            // remove the pass node from the pass report cleanly
            passReport.removeTest(passNode.get());
        }

        passNode.remove();
        failNode.remove();
        tcNameThread.remove();
    }

    // ── @AfterSuite ───────────────────────────────────────────────────────────
    public static synchronized void flush() {
        if (passReport != null) passReport.flush();
        if (failReport != null) failReport.flush();
        log.info("Reports flushed to: {}", TestUtils.getReportRoot());
    }

    // ── Internal helpers ──────────────────────────────────────────────────────

    private static void ensureNodes() {
        String tc = tcNameThread.get();
        if (passNode.get() == null && tc != null) {
            passNode.set(passReport.createTest(tc));
            failNode.set(failReport.createTest(tc));
        }
    }

    private static void log(ExtentTest node, String message, String imgPath) {
        if (node == null) return;
        if (imgPath != null && !imgPath.isBlank()) {
            try {
                node.info(message,
                        MediaEntityBuilder.createScreenCaptureFromPath(imgPath).build());
            } catch (Exception e) {
                node.info(message);
            }
        } else {
            node.info(message);
        }
    }

    private static void logWithScreenshot(ExtentTest node, String status,
                                          String imgPath, boolean pass) {
        if (node == null) return;
        try {
            if (imgPath != null && !imgPath.isBlank()) {
                var media = MediaEntityBuilder.createScreenCaptureFromPath(imgPath).build();
                if (pass) node.pass("Result: " + status, media);
                else      node.fail("Result: " + status, media);
            } else {
                if (pass) node.pass("Result: " + status);
                else      node.fail("Result: " + status);
            }
        } catch (Exception e) {
            if (pass) node.pass("Result: " + status);
            else      node.fail("Result: " + status);
        }
    }
}
