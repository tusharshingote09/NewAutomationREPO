package com.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * TestUtils
 * ─────────────────────────────────────────────────────────────────────────────
 * Single utility class covering:
 *   1. Wait methods          – waitForElement (5 min max), clickable, invisible
 *   2. JavaScriptExecutor    – click, scroll, highlight, setValue
 *   3. Screenshot            – captureStep (per-step), captureOnResult (pass/fail)
 *
 * Screenshot folder structure (auto-created at runtime):
 *
 *   reports/
 *   └── 2024-06-15_143022/              ← run timestamp
 *       ├── PASS/
 *       │   └── TC001_LoginTest/        ← TC folder
 *       │       ├── step_01.png
 *       │       └── step_02.png
 *       └── FAIL/
 *           └── TC002_InvalidLogin/
 *               ├── step_01.png
 *               └── step_02.png
 */
public class TestUtils {

    private static final Logger log = LogManager.getLogger(TestUtils.class);

    // ── run-level timestamp (set once per suite) ──────────────────────────────
    private static final String RUN_TIMESTAMP =
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HHmmss"));

    private static final String REPORT_ROOT = "reports" + File.separator + RUN_TIMESTAMP;
    private static final String PASS_ROOT   = REPORT_ROOT + File.separator + "PASS";
    private static final String FAIL_ROOT   = REPORT_ROOT + File.separator + "FAIL";

    // ── per-thread step counter (resets per test) ─────────────────────────────
    private static final ThreadLocal<Integer> stepCounter = ThreadLocal.withInitial(() -> 1);

    private TestUtils() {}

    // ═════════════════════════════════════════════════════════════════════════
    //  1. WAIT METHODS
    //     Maximum timeout = 5 minutes (300 s) as requested.
    //     Default explicit wait used everywhere = 300 s.
    // ═════════════════════════════════════════════════════════════════════════

    private static final int MAX_WAIT_SEC = 300; // 5 minutes

    /**
     * Waits up to 5 minutes for the element to be VISIBLE and returns it.
     */
    public static WebElement waitForElement(WebDriver driver, By locator) {
        log.debug("waitForElement: {}", locator);
        return new WebDriverWait(driver, Duration.ofSeconds(MAX_WAIT_SEC))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits up to 5 minutes for a @FindBy WebElement to be VISIBLE and returns it.
     */
    public static WebElement waitForElement(WebDriver driver, WebElement element) {
        log.debug("waitForElement: WebElement");
        return new WebDriverWait(driver, Duration.ofSeconds(MAX_WAIT_SEC))
                .until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Waits up to 5 minutes for the element to be CLICKABLE and returns it.
     */
    public static WebElement waitForElementClickable(WebDriver driver, By locator) {
        log.debug("waitForClickable: {}", locator);
        return new WebDriverWait(driver, Duration.ofSeconds(MAX_WAIT_SEC))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Waits up to 5 minutes for a @FindBy WebElement to be CLICKABLE and returns it.
     */
    public static WebElement waitForElementClickable(WebDriver driver, WebElement element) {
        return new WebDriverWait(driver, Duration.ofSeconds(MAX_WAIT_SEC))
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Waits up to 5 minutes for the element to be PRESENT in DOM (not necessarily visible).
     */
    public static WebElement waitForElementPresent(WebDriver driver, By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(MAX_WAIT_SEC))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Waits up to 5 minutes for the element to DISAPPEAR.
     */
    public static boolean waitForElementInvisible(WebDriver driver, By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(MAX_WAIT_SEC))
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Fluent wait – polls every 500 ms, ignores stale/missing element exceptions.
     * Useful for dynamic / AJAX elements.
     */
    public static WebElement fluentWait(WebDriver driver, By locator) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(MAX_WAIT_SEC))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .until(d -> d.findElement(locator));
    }

    // ═════════════════════════════════════════════════════════════════════════
    //  2. JAVASCRIPT EXECUTOR METHODS
    // ═════════════════════════════════════════════════════════════════════════

    private static JavascriptExecutor js(WebDriver driver) {
        return (JavascriptExecutor) driver;
    }

    /** Click via JS (useful when element is overlaid). */
    public static void jsClick(WebDriver driver, WebElement element) {
        log.info("jsClick on element");
        js(driver).executeScript("arguments[0].click();", element);
    }

    /** Set input value via JS (useful for hidden/readonly inputs). */
    public static void jsSetValue(WebDriver driver, WebElement element, String value) {
        log.info("jsSetValue: '{}'", value);
        js(driver).executeScript("arguments[0].value=arguments[1];", element, value);
    }

    /** Scroll element smoothly into centre of viewport. */
    public static void jsScrollToElement(WebDriver driver, WebElement element) {
        js(driver).executeScript(
                "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", element);
    }

    /** Scroll to top of page. */
    public static void jsScrollToTop(WebDriver driver) {
        js(driver).executeScript("window.scrollTo(0,0);");
    }

    /** Highlight element with gold border (debug aid). */
    public static void jsHighlight(WebDriver driver, WebElement element) {
        js(driver).executeScript(
                "arguments[0].style.outline='3px solid #FFD700';" +
                "arguments[0].style.backgroundColor='rgba(255,215,0,0.15)';", element);
    }

    /** Wait until document.readyState === 'complete'. */
    public static void jsWaitForPageReady(WebDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(MAX_WAIT_SEC))
                .until(d -> js(d).executeScript("return document.readyState").equals("complete"));
    }

    /** Execute arbitrary JS and return result. */
    public static Object jsExecute(WebDriver driver, String script, Object... args) {
        return js(driver).executeScript(script, args);
    }

    // ═════════════════════════════════════════════════════════════════════════
    //  3. SCREENSHOT METHODS
    //     Folder structure: reports/<timestamp>/PASS|FAIL/<TC_name>/step_NN.png
    // ═════════════════════════════════════════════════════════════════════════

    /**
     * Call this after EVERY meaningful step in a test.
     * Screenshots are numbered sequentially per test thread.
     *
     * @param driver    active WebDriver
     * @param tcName    test-case name / ID  (e.g. "TC001_SuccessfulLogin")
     * @param status    "PASS" or "FAIL"
     * @return          absolute path of saved screenshot, or "" on error
     */
    public static String captureStep(WebDriver driver, String tcName, String status) {
        int step = stepCounter.get();
        stepCounter.set(step + 1);

        String stepLabel = String.format("step_%02d", step);
        return saveScreenshot(driver, tcName, status, stepLabel);
    }

    /**
     * Call this at the END of a test (in @AfterMethod) to capture the final state.
     * Also RESETS the step counter so the next test starts from step_01.
     *
     * @param driver    active WebDriver
     * @param tcName    test-case name / ID
     * @param passed    true → saved under PASS/; false → under FAIL/
     * @return          absolute path of saved screenshot, or "" on error
     */
    public static String captureOnResult(WebDriver driver, String tcName, boolean passed) {
        String status = passed ? "PASS" : "FAIL";
        String path = saveScreenshot(driver, tcName, status, "final");
        stepCounter.set(1); // reset for next test
        return path;
    }

    /** Resets the per-thread step counter (call in @BeforeMethod). */
    public static void resetStepCounter() {
        stepCounter.set(1);
    }

    // ── internal screenshot writer ────────────────────────────────────────────

    private static String saveScreenshot(WebDriver driver, String tcName,
                                         String status, String fileName) {
        if (driver == null) return "";

        // clean TC name (strip chars not safe in folder names)
        String safeTc = tcName.replaceAll("[^a-zA-Z0-9_\\-]", "_");

        String folderPath = (status.equalsIgnoreCase("PASS") ? PASS_ROOT : FAIL_ROOT)
                            + File.separator + safeTc;
        String filePath   = folderPath + File.separator + fileName + ".png";

        try {
            Files.createDirectories(Paths.get(folderPath));
            File src  = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
            log.info("Screenshot [{}/{}] → {}", status, fileName, filePath);
            return filePath;
        } catch (IOException e) {
            log.error("Screenshot failed: {}", e.getMessage());
            return "";
        }
    }

    /** Exposes the PASS report root path (for Extent Reports embed). */
    public static String getPassRoot() { return PASS_ROOT; }

    /** Exposes the FAIL report root path (for Extent Reports embed). */
    public static String getFailRoot() { return FAIL_ROOT; }

    /** Exposes the run-level report root path. */
    public static String getReportRoot() { return REPORT_ROOT; }
}
