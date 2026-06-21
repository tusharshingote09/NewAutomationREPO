package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utilities.CoreUI;
import utilities.ScreenshotManager;

/**
 * TC_01 — Add Employee
 *
 * What you write per step:
 *   1. action (click / type / wait)  — your existing CoreUI methods
 *   2. one screenshot line           — capturePass() or capturePassAfterLoad()
 *
 * Everything else is automatic:
 *   - Fail screenshot on any action  → TestListener.onTestFailure()
 *   - Page stable wait before pass   → inside ScreenshotManager.capturePass()
 *   - Folder creation                → automatic
 */
public class testing2 extends BaseTest {

    // TC number — used as folder name in pass/ and fail/
    // TestListener reads this field by name "TC_NO"
    public static final String TC_NO = "TC_01";

    CoreUI           ui;
    ScreenshotManager ss;

    // ── Page Elements (use your existing Page Object or FindBy) ──────────────
    @FindBy(id = "username")            WebElement usernameInput;
    @FindBy(id = "password")            WebElement passwordInput;
    @FindBy(id = "btnLogin")            WebElement loginBtn;
    @FindBy(id = "menuButton")          WebElement menuBtn;
    @FindBy(xpath = "//a[text()='Employee']") WebElement employeeMenu;
    @FindBy(id = "loadingSpinner")      WebElement spinner;
    @FindBy(id = "addEmployeeBtn")      WebElement addEmployeeBtn;
    @FindBy(id = "employeeModal")       WebElement employeeModal;
    @FindBy(id = "firstName")           WebElement firstNameInput;
    @FindBy(id = "lastName")            WebElement lastNameInput;
    @FindBy(id = "email")               WebElement emailInput;
    @FindBy(id = "submitEmployee")      WebElement submitBtn;
    @FindBy(css = ".alert-success")     WebElement successMessage;
    @FindBy(css = ".employee-grid .row") WebElement gridRow;

    @BeforeMethod
    public void init() {
        PageFactory.initElements(driver, this);
        ui = new CoreUI(driver);
        ss = new ScreenshotManager(driver, ui);
    }

    @Test
    public void testAddEmployee() {

        // ── STEP 1: Login → Navigate → Fill Add Employee form ─────────────
        ui.waitForInvisible(spinner);
        ui.type(usernameInput, "admin");
        ui.type(passwordInput, "password");
        ui.click(loginBtn);
        ui.waitForInvisible(spinner);
        ui.click(menuBtn);
        ui.click(employeeMenu);
        ui.waitForInvisible(spinner);
        ui.click(addEmployeeBtn);
        ui.waitForModalOpen(employeeModal);
        ui.type(firstNameInput, "John");
        ui.type(lastNameInput, "Doe");
        ui.type(emailInput, "john.doe@company.com");

        // Evidence: modal open + form filled
        ss.capturePass(TC_NO, "Step1_AddEmployeeFormFilled", employeeModal);

        // ── STEP 2: Submit → Verify grid updated + modal closed ────────────
        ui.click(submitBtn);
        ui.waitForInvisible(spinner);
        ui.waitForModalClose(employeeModal);
        ui.waitForElement(successMessage);

        // Evidence: grid updated + success toast + modal closed
        ss.capturePassAfterLoad(TC_NO, "Step2_EmployeeAddedInGrid", spinner);
    }
}
