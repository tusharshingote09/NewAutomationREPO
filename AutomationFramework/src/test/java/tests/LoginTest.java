package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utilities.CoreUI;
import utilities.ScreenshotUtils;
import variables.TestData;

public class LoginTest extends BaseTest {

	@Test
	public void verifyLogin() {
		public String tcID = "TC_001";
		takeStep(tcID, "Step_1_Navigation");

	    LoginPage login =
	            new LoginPage(driver);

	    takeStep(tcID, "Step_2_Login_Details_Entered");
	    login.login(
	            TestData.username,
	            TestData.password);

	    takeStep(tcID, "Step_3_Dashboard_Verification");
	}}













/*
 * package tests;
 * 
 * import org.testng.Assert; import org.testng.annotations.Test;
 * 
 * import base.BaseTest;
 * 
 * import pages.LoginPage;
 * 
 * import utilities.PropertyUtils; import utilities.ScreenshotUtils;
 * 
 * public class LoginTest extends BaseTest {
 * 
 * 
 * ========================================= VALID LOGIN
 * =========================================
 * 
 * 
 * @Test public void TC_01_ValidLogin() {
 * 
 * String testCaseName = "TC_01_ValidLogin";
 * 
 * LoginPage loginPage = new LoginPage(driver);
 * 
 * 
 * STEP 1
 * 
 * 
 * ScreenshotUtils.captureScreenshot(
 * 
 * driver,
 * 
 * "Pass",
 * 
 * testCaseName,
 * 
 * "Step_1_Login_Page");
 * 
 * 
 * STEP 2
 * 
 * 
 * loginPage.login(
 * 
 * PropertyUtils.getProperty("username"),
 * 
 * PropertyUtils.getProperty("password"));
 * 
 * ScreenshotUtils.captureScreenshot(
 * 
 * driver,
 * 
 * "Pass",
 * 
 * testCaseName,
 * 
 * "Step_2_Login_Performed");
 * 
 * 
 * VALIDATION
 * 
 * 
 * Assert.assertTrue(
 * 
 * loginPage.isDashboardDisplayed(),
 * 
 * "Dashboard not displayed");
 * 
 * 
 * STEP 3
 * 
 * 
 * ScreenshotUtils.captureScreenshot(
 * 
 * driver,
 * 
 * "Pass",
 * 
 * testCaseName,
 * 
 * "Step_3_Dashboard_Displayed"); }
 * 
 * 
 * ========================================= INVALID LOGIN
 * =========================================
 * 
 * 
 * @Test public void TC_02_InvalidLogin() {
 * 
 * String testCaseName = "TC_02_InvalidLogin";
 * 
 * LoginPage loginPage = new LoginPage(driver);
 * 
 * try {
 * 
 * 
 * STEP 1
 * 
 * 
 * ScreenshotUtils.captureScreenshot(
 * 
 * driver,
 * 
 * "Pass",
 * 
 * testCaseName,
 * 
 * "Step_1_Login_Page");
 * 
 * 
 * STEP 2
 * 
 * 
 * loginPage.login(
 * 
 * "WrongUser",
 * 
 * "WrongPassword");
 * 
 * ScreenshotUtils.captureScreenshot(
 * 
 * driver,
 * 
 * "Pass",
 * 
 * testCaseName,
 * 
 * "Step_2_Invalid_Login");
 * 
 * 
 * VALIDATION
 * 
 * 
 * String actualMessage = loginPage .getInvalidCredentialMessage();
 * 
 * String expectedMessage = "Invalid credentials";
 * 
 * Assert.assertEquals(
 * 
 * actualMessage,
 * 
 * expectedMessage);
 * 
 * 
 * STEP 3
 * 
 * 
 * ScreenshotUtils.captureScreenshot(
 * 
 * driver,
 * 
 * "Pass",
 * 
 * testCaseName,
 * 
 * "Step_3_Error_Message_Displayed"); }
 * 
 * catch (Exception e) {
 * 
 * ScreenshotUtils.captureScreenshot(
 * 
 * driver,
 * 
 * "Fail",
 * 
 * testCaseName,
 * 
 * "Error");
 * 
 * throw e; } } }
 */