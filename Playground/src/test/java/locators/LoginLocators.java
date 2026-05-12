package locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.CoreUI;

public class LoginLocators {

    WebDriver driver;

    public LoginLocators(
            WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(
                driver,
                this);
    }

    @FindBy(name = "username")
    private WebElement usernameTextbox;

    public WebElement getUsernameTextbox() {

        return CoreUI.waitForElement(
                driver,
                usernameTextbox);
    }

    @FindBy(name = "password")
    private WebElement passwordTextbox;

    public WebElement getPasswordTextbox() {

        return CoreUI.waitForElement(
                driver,
                passwordTextbox);
    }

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    public WebElement getLoginButton() {

        return CoreUI.waitForClickable(
                driver,
                loginButton);
    }
}