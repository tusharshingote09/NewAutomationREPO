package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath = "//input[@name='username']")
    private WebElement usernameTextbox;

    public WebElement getUsernameTextbox() {

        return usernameTextbox;
    }

    @FindBy(xpath = "//input[@name='password']")
    private WebElement passwordTextbox;

    public WebElement getPasswordTextbox() {

        return passwordTextbox;
    }

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    public WebElement getLoginButton() {

        return loginButton;
    }
}