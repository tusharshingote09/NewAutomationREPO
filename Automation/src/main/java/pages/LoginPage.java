package pages;

import org.openqa.selenium.WebDriver;

import locators.LoginLocators;
import utils.CoreUI;

public class LoginPage {

    WebDriver driver;

    LoginLocators loginLocators;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        loginLocators = new LoginLocators(driver);
    }

    public void login(String username, String password) {

        CoreUI.waitForElement(driver,loginLocators.getUsernameTextbox(),6);

        loginLocators.getUsernameTextbox().sendKeys(username);

        loginLocators.getPasswordTextbox().sendKeys(password);

        loginLocators.getLoginBtn().click();
    }
}