package utilities;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class CoreUI {

    private WebDriver driver;

    public CoreUI(WebDriver driver) {
        this.driver = driver;
    }

    /*
     * =========================================
     * WAIT METHODS
     * =========================================
     */

    public  WebElement waitForElement(

            WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                     
                        Duration.ofSeconds(10));

        return wait.until(
                ExpectedConditions
                        .visibilityOf(element));
    }

    public  WebElement waitForClickable(
            WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                       
                        Duration.ofSeconds(10));

        return wait.until(
                ExpectedConditions
                        .elementToBeClickable(element));
    }

    /*
     * =========================================
     * TYPE METHOD
     * =========================================
     */

    public  void type(
            WebElement element,
            String text) {

        try {

            waitForElement(element);

            element.clear();

            element.sendKeys(text);

        } catch (Exception e) {

            jsSetValue(element, text);
        }
    }

    /*
     * =========================================
     * CLICK METHOD
     * =========================================
     */

    public void click(
            
            WebElement element) {

        try {

            waitForClickable(element);

            element.click();

        } catch (Exception e) {

            jsClick(element);
        }
    }

    /*
     * =========================================
     * JS CLICK
     * =========================================
     */

    public void jsClick(
           
            WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                element);
    }

    /*
     * =========================================
     * JS TYPE
     * =========================================
     */

    public  void jsSetValue(
           
            WebElement element,
            String value) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].value=arguments[1]",
                element,
                value);
    }

    /*
     * =========================================
     * HARD WAIT
     * =========================================
     */

    public  void hardWait(
            int seconds) {

        try {

            Thread.sleep(seconds * 1000);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    
 // ─── PASTE BELOW INTO YOUR CoreUI CLASS ───────────────────────────────────────


    /*
     * =========================================
     * WAIT FOR ELEMENT INVISIBLE
     * Use before screenshot when a spinner/loader
     * must disappear before capturing the page.
     *
     * Usage: CoreUI.waitForInvisible(spinnerElement);
     * =========================================
     */
    public void waitForInvisible(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.invisibilityOf(element));
        } catch (Exception ignored) {
            // Element may not exist at all — that is fine, proceed
        }
    }

    /*
     * =========================================
     * WAIT FOR ELEMENT INVISIBLE — WITH CUSTOM TIMEOUT
     *
     * Usage: CoreUI.waitForInvisible(spinnerElement, 20);
     * =========================================
     */
    public void waitForInvisible(WebElement element, int seconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            wait.until(ExpectedConditions.invisibilityOf(element));
        } catch (Exception ignored) {
            // Element may not exist at all — that is fine, proceed
        }
    }

    /*
     * =========================================
     * WAIT FOR PAGE READY
     * Waits for:
     *   1. document.readyState === "complete"
     *   2. jQuery AJAX idle (if jQuery is on page)
     *   3. 300ms buffer for CSS animations
     *
     * Call this before every PASS screenshot.
     * Already called internally by ScreenshotManager.capturePass()
     * so you do NOT need to call it manually in TC.
     * =========================================
     */
    public void waitForPageReady() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // 1. JS readyState
            wait.until(d ->
                ((JavascriptExecutor) d)
                    .executeScript("return document.readyState")
                    .equals("complete")
            );

            // 2. jQuery AJAX idle
            wait.until(d -> {
                try {
                    Long active = (Long) ((JavascriptExecutor) d)
                        .executeScript(
                            "return (typeof jQuery !== 'undefined') ? jQuery.active : 0"
                        );
                    return active == 0;
                } catch (Exception e) {
                    return true;
                }
            });

            // 3. Animation settle buffer
            Thread.sleep(300);

        } catch (Exception ignored) {}
    }

    /*
     * =========================================
     * WAIT FOR MODAL OPEN
     * Waits for a modal/dialog to be fully visible
     * before screenshot is taken.
     *
     * Usage: CoreUI.waitForModalOpen(modalElement);
     * =========================================
     */
    public void waitForModalOpen(WebElement modalElement) {
        waitForModalOpen(modalElement, 15);
    }

    public void waitForModalOpen(WebElement modalElement, int seconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            wait.until(ExpectedConditions.visibilityOf(modalElement));
            waitForPageReady(); // ensure content inside modal is also loaded
        } catch (Exception e) {
            throw new RuntimeException("Modal did not open within " + seconds + "s : " + e.getMessage());
        }
    }

    /*
     * =========================================
     * WAIT FOR MODAL CLOSE
     * Waits for a modal to fully disappear.
     *
     * Usage: CoreUI.waitForModalClose(modalElement);
     * =========================================
     */
    public void waitForModalClose(WebElement modalElement) {
        waitForModalClose(modalElement, 15);
    }

    public void waitForModalClose(WebElement modalElement, int seconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            wait.until(ExpectedConditions.invisibilityOf(modalElement));
        } catch (Exception ignored) {}
    }

    /*
     * =========================================
     * WAIT FOR TEXT PRESENT IN ELEMENT
     * Useful before screenshot to confirm
     * dynamic content has loaded into element.
     *
     * Usage: CoreUI.waitForTextInElement(element, "Success");
     * =========================================
     */
    public void waitForTextInElement(WebElement element, String expectedText) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.textToBePresentInElement(element, expectedText));
        } catch (Exception e) {
            throw new RuntimeException(
                "Text '" + expectedText + "' not found in element within 15s"
            );
        }
    }

    /*
     * =========================================
     * WAIT FOR ELEMENT VISIBLE — BY LOCATOR (By)
     * Use when element is not yet in DOM.
     * Overloads your existing waitForElement(WebElement).
     *
     * Usage: CoreUI.waitForElement(By.id("grid"), 10);
     * =========================================
     */
    public WebElement waitForElement(By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /*
     * =========================================
     * IS ELEMENT PRESENT (no throw)
     * Safe check — returns false instead of throwing.
     * Useful in assertions before screenshot.
     *
     * Usage: boolean present = CoreUI.isPresent(By.id("modal"));
     * =========================================
     */
    public boolean isPresent(By locator) {
        try {
            return !driver.findElements(locator).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /*
     * =========================================
     * IS ELEMENT VISIBLE (no throw)
     * Checks displayed state safely.
     *
     * Usage: boolean visible = CoreUI.isVisible(element);
     * =========================================
     */
    public boolean isVisible(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

// ─── END OF METHODS TO PASTE ──────────────────────────────────────────────────

}







/*
 * package utilities;
 * 
 * import java.time.Duration; import org.openqa.selenium.*; import
 * org.openqa.selenium.support.ui.*;
 * 
 * public class CoreUI {
 * 
 * 
 * ========================================= WAIT FOR ELEMENT VISIBLE
 * =========================================
 * 
 * 
 * public static WebElement waitForElement( WebDriver driver, WebElement
 * element) {
 * 
 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(
 * Integer.parseInt( PropertyUtils.getProperty("explicitWait"))));
 * 
 * return wait.until( ExpectedConditions.visibilityOf(element)); }
 * 
 * 
 * ========================================= WAIT FOR ELEMENT CLICKABLE
 * =========================================
 * 
 * 
 * public static WebElement waitForClickable( WebDriver driver, WebElement
 * element) {
 * 
 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(
 * Integer.parseInt( PropertyUtils.getProperty("explicitWait"))));
 * 
 * return wait.until( ExpectedConditions.elementToBeClickable(element)); }
 * 
 * 
 * ========================================= TYPE TEXT
 * =========================================
 * 
 * 
 * public static void type( WebDriver driver, WebElement element, String text) {
 * 
 * waitForElement(driver, element);
 * 
 * element.clear();
 * 
 * element.sendKeys(text); }
 * 
 * 
 * ========================================= CLICK
 * =========================================
 * 
 * 
 * public static void click( WebDriver driver, WebElement element) {
 * 
 * waitForClickable(driver, element);
 * 
 * element.click(); }
 * 
 * 
 * ========================================= GET TEXT
 * =========================================
 * 
 * 
 * public static String getText( WebDriver driver, WebElement element) {
 * 
 * waitForElement(driver, element);
 * 
 * return element.getText().trim(); }
 * 
 * 
 * ========================================= JS CLICK
 * =========================================
 * 
 * 
 * public static void jsClick( WebDriver driver, WebElement element) {
 * 
 * waitForElement(driver, element);
 * 
 * JavascriptExecutor js = (JavascriptExecutor) driver;
 * 
 * js.executeScript( "arguments[0].click();", element); }
 * 
 * 
 * ========================================= SCROLL TO ELEMENT
 * =========================================
 * 
 * 
 * public static void scrollToElement( WebDriver driver, WebElement element) {
 * 
 * JavascriptExecutor js = (JavascriptExecutor) driver;
 * 
 * js.executeScript( "arguments[0].scrollIntoView(true);", element); }
 * 
 * 
 * ========================================= DROPDOWN BY VISIBLE TEXT
 * =========================================
 * 
 * 
 * public static void selectByVisibleText( WebDriver driver, WebElement element,
 * String text) {
 * 
 * waitForElement(driver, element);
 * 
 * Select select = new Select(element);
 * 
 * select.selectByVisibleText(text); }
 * 
 * 
 * ========================================= IS DISPLAYED
 * =========================================
 * 
 * 
 * public static boolean isDisplayed( WebDriver driver, WebElement element) {
 * 
 * try {
 * 
 * waitForElement(driver, element);
 * 
 * return element.isDisplayed(); }
 * 
 * catch (Exception e) {
 * 
 * return false; } }
 * 
 * 
 * ========================================= DELAY
 * =========================================
 * 
 * 
 * public static void delay(int seconds) {
 * 
 * try {
 * 
 * Thread.sleep(seconds * 1000);
 * 
 * }
 * 
 * catch (Exception e) {
 * 
 * e.printStackTrace(); } } }
 */