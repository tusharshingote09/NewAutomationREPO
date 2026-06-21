package com.framework.base;

import com.framework.utils.TestUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * BasePage – parent for all Page Objects.
 *
 * Provides clean, concise wrappers around WebDriver interactions.
 * All wait logic is delegated to TestUtils so there is a single source of truth.
 *
 * @FindBy fields are initialised via PageFactory in the constructor.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final Logger    log = LogManager.getLogger(getClass());

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ─────────────────────────────────────────────────────────
    //  Element getters  (return type: WebElement)
    //  These are the typed getter methods used in Page Objects.
    // ─────────────────────────────────────────────────────────

    /** Wait for element by By locator → returns visible WebElement. */
    public WebElement getElement(By locator) {
        return TestUtils.waitForElement(driver, locator);
    }

    /**
     * Wait for a @FindBy-annotated WebElement → returns visible WebElement.
     * Used in page-level typed getters:
     *
     *   {@code @FindBy(id = "username")}
     *   {@code private WebElement usernameField;}
     *
     *   {@code public WebElement getUsernameField() { return getElement(usernameField); }}
     */
    public WebElement getElement(WebElement element) {
        return TestUtils.waitForElement(driver, element);
    }

    /** Wait for element to be clickable by By locator → returns WebElement. */
    public WebElement getClickableElement(By locator) {
        return TestUtils.waitForElementClickable(driver, locator);
    }

    /** Wait for @FindBy element to be clickable → returns WebElement. */
    public WebElement getClickableElement(WebElement element) {
        return TestUtils.waitForElementClickable(driver, element);
    }

    /** Returns list of all visible matching elements. */
    public List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }

    // ─────────────────────────────────────────────────────────
    //  Core interactions
    // ─────────────────────────────────────────────────────────

    public void click(By locator) {
        log.info("click: {}", locator);
        getClickableElement(locator).click();
    }

    public void click(WebElement element) {
        log.info("click: element");
        getClickableElement(element).click();
    }

    public void type(By locator, String text) {
        log.info("type '{}' → {}", text, locator);
        WebElement el = getElement(locator);
        el.clear();
        el.sendKeys(text);
    }

    public void type(WebElement element, String text) {
        log.info("type '{}'", text);
        WebElement el = getElement(element);
        el.clear();
        el.sendKeys(text);
    }

    public String getText(By locator) {
        return getElement(locator).getText().trim();
    }

    public String getText(WebElement element) {
        return getElement(element).getText().trim();
    }

    public String getAttribute(By locator, String attr) {
        return getElement(locator).getAttribute(attr);
    }

    public boolean isDisplayed(By locator) {
        try { return driver.findElement(locator).isDisplayed(); }
        catch (NoSuchElementException | StaleElementReferenceException e) { return false; }
    }

    public void selectByText(By locator, String text) {
        new Select(getElement(locator)).selectByVisibleText(text);
    }

    // ─────────────────────────────────────────────────────────
    //  JS helpers (delegate to TestUtils)
    // ─────────────────────────────────────────────────────────

    public void jsClick(WebElement element) {
        TestUtils.jsClick(driver, element);
    }

    public void jsSetValue(WebElement element, String value) {
        TestUtils.jsSetValue(driver, element, value);
    }

    public void scrollToElement(WebElement element) {
        TestUtils.jsScrollToElement(driver, element);
    }

    public void highlightElement(WebElement element) {
        TestUtils.jsHighlight(driver, element);
    }

    // ─────────────────────────────────────────────────────────
    //  Navigation
    // ─────────────────────────────────────────────────────────

    public void navigateTo(String url) {
        log.info("navigate → {}", url);
        driver.get(url);
        TestUtils.jsWaitForPageReady(driver);
    }

    public String getCurrentUrl() { return driver.getCurrentUrl(); }
    public String getTitle()      { return driver.getTitle(); }
    public void   back()          { driver.navigate().back(); }
    public void   refresh()       { driver.navigate().refresh(); }
}
