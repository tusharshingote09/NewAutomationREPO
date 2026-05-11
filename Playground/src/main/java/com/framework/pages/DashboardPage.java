package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * DashboardPage – Page Object for the secure area after login.
 */
public class DashboardPage extends BasePage {

    @FindBy(css = "h2")
    private WebElement heading;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutLink;

    private static final By HEADING     = By.cssSelector("h2");
    private static final By LOGOUT_LINK = By.cssSelector("a[href='/logout']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    // ── Typed WebElement getters ──────────────────────────────

    public WebElement getHeading() {
        return getElement(heading);
    }

    public WebElement getLogoutLink() {
        return getClickableElement(logoutLink);
    }

    // ── Actions ───────────────────────────────────────────────

    public void logout() {
        log.info("logout");
        scrollToElement(getLogoutLink());
        click(getLogoutLink());
    }

    // ── State helpers ─────────────────────────────────────────

    public boolean isPageLoaded()  { return isDisplayed(HEADING) && getHeadingText().toLowerCase().contains("secure"); }
    public String  getHeadingText(){ return getText(getHeading()); }
}
