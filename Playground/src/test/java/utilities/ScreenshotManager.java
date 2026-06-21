package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotManager
 *
 * Works with your existing CoreUI (non-static, driver via setDriver).
 * Uses CoreUI.waitForPageReady() internally before every PASS screenshot
 * so you never capture a loading page.
 *
 * FOLDER STRUCTURE PRODUCED:
 *
 *   screenshots/
 *   └── 2025-01-15_10-30-00/          ← one folder per test run
 *       ├── pass/
 *       │   └── TC_01/
 *       │       ├── Step1_FormFilled/
 *       │       │   └── TC_01_Step1_FormFilled.png
 *       │       └── Step2_GridUpdated/
 *       │           └── TC_01_Step2_GridUpdated.png
 *       └── fail/
 *           └── TC_01/
 *               ├── Step1_FormFilled_FAIL/
 *               │   └── TC_01_Step1_FormFilled_FAIL.png
 *               └── AUTO_FAIL_testAddEmployee/
 *                   └── TC_01_AUTO_FAIL_testAddEmployee.png
 *
 * RULES:
 *   - If Step 1 fails  → test stops → TC_01 folder only appears in fail/
 *   - If Step 1 passes → screenshot in pass/TC_01/Step1.../
 *   - If Step 2 fails  → screenshot in fail/TC_01/Step2.../
 *   - AUTO_FAIL shot   → taken by TestListener on any unhandled exception
 */
public class ScreenshotManager {

    private static final String ROOT = "screenshots";

    // One timestamp per JVM run — shared across all TCs in same suite run
    private static volatile String runTimestamp = null;
    private static final Object    LOCK         = new Object();

    private final WebDriver driver;
    private final CoreUI    coreUI;

    public ScreenshotManager(WebDriver driver, CoreUI coreUI) {
        this.driver  = driver;
        this.coreUI  = coreUI;
    }

    /*
     * =========================================
     * CAPTURE PASS SCREENSHOT
     *
     * Call at your evidence checkpoint in the TC.
     * Waits for page to be fully stable before capturing.
     *
     * Usage:
     *   screenshotManager.capturePass(TC_NO, "Step1_FormFilled");
     * =========================================
     */
    public void capturePass(String tcNo, String stepLabel) {
        coreUI.waitForPageReady();          // waits JS ready + jQuery idle + 300ms buffer
        save("pass", tcNo, stepLabel);
    }

    /*
     * =========================================
     * CAPTURE PASS — WAIT FOR ELEMENT FIRST
     *
     * Use when a modal or specific element must
     * be visible before the screenshot is taken.
     *
     * Usage:
     *   screenshotManager.capturePass(TC_NO, "Step1_Modal", modalElement);
     * =========================================
     */
    public void capturePass(String tcNo, String stepLabel, WebElement waitForElement) {
        coreUI.waitForModalOpen(waitForElement);  // waits visible + pageReady inside
        save("pass", tcNo, stepLabel);
    }

    /*
     * =========================================
     * CAPTURE PASS — WAIT FOR SPINNER TO HIDE FIRST
     *
     * Use when a loader/spinner must disappear
     * before the screenshot is taken.
     *
     * Usage:
     *   screenshotManager.capturePassAfterLoad(TC_NO, "Step2_Grid", spinnerElement);
     * =========================================
     */
    public void capturePassAfterLoad(String tcNo, String stepLabel, WebElement spinner) {
        coreUI.waitForInvisible(spinner);
        coreUI.waitForPageReady();
        save("pass", tcNo, stepLabel);
    }

    /*
     * =========================================
     * CAPTURE FAIL SCREENSHOT
     *
     * Call in your catch block OR let TestListener call it automatically.
     * NO page wait — captures the broken state immediately.
     *
     * Usage:
     *   screenshotManager.captureFail(TC_NO, "Step1_FormFilled_FAIL");
     * =========================================
     */
    public void captureFail(String tcNo, String stepLabel) {
        save("fail", tcNo, stepLabel);      // intentionally no wait
    }

    /*
     * =========================================
     * RESET TIMESTAMP (optional)
     * Call from @AfterSuite if you want a fresh
     * timestamp folder for every suite re-run.
     * =========================================
     */
    public static void resetTimestamp() {
        synchronized (LOCK) {
            runTimestamp = null;
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // INTERNALS
    // ─────────────────────────────────────────────────────────────────────────

    /*
     * Builds path and writes screenshot file.
     *
     * Path: screenshots/<timestamp>/<status>/<tcNo>/<stepLabel>/<tcNo>_<stepLabel>.png
     */
    private void save(String status, String tcNo, String stepLabel) {
        String tc   = clean(tcNo);
        String step = clean(stepLabel);
        String path = String.join(
                File.separator,
                ROOT, getTimestamp(), status, tc, step, tc + "_" + step + ".png"
        );
        try {
            File dest = new File(path);
            FileUtils.forceMkdirParent(dest);
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, dest);
            System.out.println("[SS][" + status.toUpperCase() + "] " + path);
        } catch (IOException e) {
            System.err.println("[SS] ERROR saving screenshot: " + path + " — " + e.getMessage());
        }
    }

    private static String getTimestamp() {
        if (runTimestamp == null) {
            synchronized (LOCK) {
                if (runTimestamp == null) {
                    runTimestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
                }
            }
        }
        return runTimestamp;
    }

    // Strips characters unsafe for folder names
    private static String clean(String s) {
        return (s == null ? "unknown" : s).replaceAll("[^a-zA-Z0-9_\\-]", "_");
    }
}
