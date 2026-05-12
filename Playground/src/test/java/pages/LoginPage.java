/*package pages;

import base.BasePage;
import locators.LoginLocators;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    LoginLocators locators;

    public LoginPage(WebDriver driver) {

        super(driver);

        locators = new LoginLocators();
    }

    public void enterUsername(String username) {

        type(locators.getUsernameTextbox(),
                username);
    }

    public void enterPassword(String password) {

        type(locators.getPasswordTextbox(),
                password);
    }

    public void clickLogin() {

        click(locators.getLoginButton());
    }

    public void login(String username,
                      String password) {

        enterUsername(username);

        enterPassword(password);

        clickLogin();
    }

    public String getInvalidMessage() {

        return getText(
                locators.getInvalidMessage());
    }
}
*/




package pages;

import org.openqa.selenium.WebDriver;

import locators.LoginLocators;
import utilities.CoreUI;

public class LoginPage {

    WebDriver driver;

    LoginLocators locator;

    public LoginPage(
            WebDriver driver) {

        this.driver = driver;

        locator =
                new LoginLocators(driver);
    }

    public void login(
            String username,
            String password) {

        CoreUI.type(
                driver,
                locator.getUsernameTextbox(),
                username);

        CoreUI.type(
                driver,
                locator.getPasswordTextbox(),
                password);

        CoreUI.click(
                driver,
                locator.getLoginButton());
    }
}














