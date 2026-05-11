package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.DashboardPage;
import com.framework.pages.LoginPage;
import com.framework.utils.ReportManager;
import com.framework.utils.TestUtils;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * LoginTest – sample test class demonstrating the framework.
 *
 * After each meaningful step:
 *   1. Capture a screenshot via TestUtils.captureStep(...)
 *   2. Log the step + screenshot to the report via ReportManager.logStep(...)
 *
 * BaseTest @AfterMethod automatically captures the final screenshot
 * and routes it to PASS_Report.html or FAIL_Report.html.
 */
public class LoginTest extends BaseTest {

    // ── TC001 : Successful login ──────────────────────────────

    @Test(groups = {"smoke", "regression"}, priority = 1,
          description = "TC001 – Valid credentials should log the user in")
    public void TC001_SuccessfulLogin() {

        LoginPage login = new LoginPage(driver());

        // Step 1 – verify login page loaded
        assertThat(login.isPageLoaded()).as("Login page should be loaded").isTrue();
        String s1 = TestUtils.captureStep(driver(), "TC001_SuccessfulLogin", "PASS");
        ReportManager.logStep("Login page loaded", s1);

        // Step 2 – enter credentials from config.properties
        login.enterUsername(config.getUsername())
             .enterPassword(config.getPassword());
        String s2 = TestUtils.captureStep(driver(), "TC001_SuccessfulLogin", "PASS");
        ReportManager.logStep("Credentials entered", s2);

        // Step 3 – submit
        login.clickLogin();
        String s3 = TestUtils.captureStep(driver(), "TC001_SuccessfulLogin", "PASS");
        ReportManager.logStep("Login button clicked", s3);

        // Assert
        assertThat(login.isLoginSuccessful()).as("Success banner should appear").isTrue();
        assertThat(login.getSuccessText()).contains("You logged into a secure area");

        DashboardPage dash = new DashboardPage(driver());
        assertThat(dash.isPageLoaded()).as("Dashboard should load").isTrue();
        ReportManager.logStep("Dashboard loaded: " + dash.getHeadingText(), null);
    }

    // ── TC002 : Invalid credentials ───────────────────────────

    @Test(groups = {"regression"}, priority = 2,
          description = "TC002 – Invalid credentials should show an error")
    public void TC002_InvalidCredentials() {

        LoginPage login = new LoginPage(driver());

        login.login("wrong_user", "wrong_pass");
        String s1 = TestUtils.captureStep(driver(), "TC002_InvalidCredentials", "FAIL");
        ReportManager.logStep("Submitted invalid credentials", s1);

        assertThat(login.isLoginFailed()).as("Error banner should appear").isTrue();
        assertThat(login.getErrorText()).contains("Your username is invalid");
        ReportManager.logStep("Error message verified: " + login.getErrorText(), null);
    }

    // ── TC003 : Empty credentials ─────────────────────────────

    @Test(groups = {"regression"}, priority = 3,
          description = "TC003 – Empty credentials should show an error")
    public void TC003_EmptyCredentials() {

        LoginPage login = new LoginPage(driver());

        login.login("", "");
        String s1 = TestUtils.captureStep(driver(), "TC003_EmptyCredentials", "FAIL");
        ReportManager.logStep("Submitted empty credentials", s1);

        assertThat(login.isLoginFailed()).as("Error banner should appear for empty input").isTrue();
        ReportManager.logStep("Error shown for empty credentials", null);
    }

    // ── TC004 : JS click login ────────────────────────────────

    @Test(groups = {"regression"}, priority = 4,
          description = "TC004 – Login using JavaScriptExecutor click")
    public void TC004_JsClickLogin() {

        LoginPage login = new LoginPage(driver());

        login.enterUsername(config.getUsername())
             .enterPassword(config.getPassword());
        String s1 = TestUtils.captureStep(driver(), "TC004_JsClickLogin", "PASS");
        ReportManager.logStep("Credentials entered for JS click test", s1);

        login.jsClickLogin();
        String s2 = TestUtils.captureStep(driver(), "TC004_JsClickLogin", "PASS");
        ReportManager.logStep("Clicked login button via JavaScriptExecutor", s2);

        assertThat(login.isLoginSuccessful()).as("Login should succeed with JS click").isTrue();
        ReportManager.logStep("Login success verified via JS click", null);
    }

    // ── TC005 : Logout ────────────────────────────────────────

    @Test(groups = {"smoke", "regression"}, priority = 5,
          description = "TC005 – User should be able to log out")
    public void TC005_Logout() {

        LoginPage login = new LoginPage(driver());
        login.login(config.getUsername(), config.getPassword());
        String s1 = TestUtils.captureStep(driver(), "TC005_Logout", "PASS");
        ReportManager.logStep("Logged in successfully", s1);

        DashboardPage dash = new DashboardPage(driver());
        assertThat(dash.isPageLoaded()).isTrue();

        dash.logout();
        String s2 = TestUtils.captureStep(driver(), "TC005_Logout", "PASS");
        ReportManager.logStep("Logout clicked – back on login page", s2);

        assertThat(login.isPageLoaded()).as("Login page should re-appear after logout").isTrue();
        ReportManager.logStep("Logout verified successfully", null);
    }

    // ── TC006 : Data-driven ───────────────────────────────────

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
            { "tomsmith",   "SuperSecretPassword!", true  },
            { "bad_user",   "bad_pass",             false },
            { "",           "",                     false },
        };
    }

    @Test(dataProvider = "loginData", groups = {"regression"}, priority = 6,
          description = "TC006 – Data-driven login covering multiple credential sets")
    public void TC006_DataDrivenLogin(String username, String password, boolean expectPass) {

        String tcName = "TC006_DataDriven_" + username.replaceAll("[^a-zA-Z0-9]", "_");
        LoginPage login = new LoginPage(driver());

        login.login(username, password);
        String s1 = TestUtils.captureStep(driver(), tcName, expectPass ? "PASS" : "FAIL");
        ReportManager.logStep("Login attempted for user: '" + username + "'", s1);

        if (expectPass) {
            assertThat(login.isLoginSuccessful())
                    .as("Expected login success for: " + username).isTrue();
            ReportManager.logStep("Login succeeded as expected", null);
        } else {
            assertThat(login.isLoginFailed())
                    .as("Expected login failure for: " + username).isTrue();
            ReportManager.logStep("Login failure shown as expected", null);
        }
    }
}
