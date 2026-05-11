package locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

public class LoginLocators {

    WebDriver driver;

    public LoginLocators(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@name='username']")
    private WebElement username;

    public WebElement getUsernameTextbox() {
        return username;
    }

    @FindBy(xpath = "//input[@name='password']")
    private WebElement password;

    public WebElement getPasswordTextbox() {
        return password;
    }

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginBtn;

    public WebElement getLoginBtn() {
        return loginBtn;
    }
}