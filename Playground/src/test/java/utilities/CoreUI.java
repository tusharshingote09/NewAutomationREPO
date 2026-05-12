
package utilities;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CoreUI {

    /*
     * =========================================
     * WAIT METHODS
     * =========================================
     */

    public static WebElement waitForElement(
            WebDriver driver,
            WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10));

        return wait.until(
                ExpectedConditions
                        .visibilityOf(element));
    }

    public static WebElement waitForClickable(
            WebDriver driver,
            WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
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

    public static void type(
            WebDriver driver,
            WebElement element,
            String text) {

        try {

            waitForElement(driver, element);

            element.clear();

            element.sendKeys(text);

        } catch (Exception e) {

            jsSetValue(driver, element, text);
        }
    }

    /*
     * =========================================
     * CLICK METHOD
     * =========================================
     */

    public static void click(
            WebDriver driver,
            WebElement element) {

        try {

            waitForClickable(driver, element);

            element.click();

        } catch (Exception e) {

            jsClick(driver, element);
        }
    }

    /*
     * =========================================
     * JS CLICK
     * =========================================
     */

    public static void jsClick(
            WebDriver driver,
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

    public static void jsSetValue(
            WebDriver driver,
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

    public static void hardWait(
            int seconds) {

        try {

            Thread.sleep(seconds * 1000);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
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