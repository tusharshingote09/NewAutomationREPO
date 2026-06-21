package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage – Page Object for the login screen.
 *
 * Pattern used throughout the framework:
 *   1. Declare @FindBy field  (PageFactory initialises it via BasePage constructor)
 *   2. Expose a typed getter that returns WebElement  (with built-in wait)
 *   3. Build action methods on top of those getters
 */
public class LoginPage extends BasePage {

    // ── @FindBy locators ──────────────────────────────────────
    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(css = ".flash.success")
    private WebElement successMessage;

    @FindBy(css = ".flash.error")
    private WebElement errorMessage;

    // ── By locators (for dynamic lookups) ────────────────────
    private static final By SUCCESS_MSG  = By.cssSelector(".flash.success");
    private static final By ERROR_MSG    = By.cssSelector(".flash.error");
    private static final By PAGE_HEADING = By.tagName("h2");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ── Typed WebElement getters ──────────────────────────────

    public WebElement getUsernameField() {
        return getElement(usernameField);        // waits via @FindBy proxy
    }

    public WebElement getPasswordField() {
        return getElement(passwordField);
    }

    public WebElement getLoginButton() {
        return getClickableElement(loginButton);
    }

    public WebElement getSuccessMessage() {
        return getElement(SUCCESS_MSG);
    }

    public WebElement getErrorMessage() {
        return getElement(ERROR_MSG);
    }

    // ── Actions ───────────────────────────────────────────────

    public LoginPage enterUsername(String username) {
        log.info("enterUsername: '{}'", username);
        type(getUsernameField(), username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        log.info("enterPassword: '****'");
        type(getPasswordField(), password);
        return this;
    }

    public void clickLogin() {
        log.info("clickLogin");
        click(getLoginButton());
    }

    public void jsClickLogin() {
        log.info("jsClickLogin");
        jsClick(getLoginButton());
    }

    /** Full login in one call – fluent chain internally. */
    public void login(String username, String password) {
        enterUsername(username).enterPassword(password);
        clickLogin();
    }

    // ── State helpers ─────────────────────────────────────────

    public boolean isLoginSuccessful()  { return isDisplayed(SUCCESS_MSG); }
    public boolean isLoginFailed()      { return isDisplayed(ERROR_MSG); }
    public String  getSuccessText()     { return getText(getSuccessMessage()); }
    public String  getErrorText()       { return getText(getErrorMessage()); }
    public boolean isPageLoaded()       { return isDisplayed(PAGE_HEADING); }
}
