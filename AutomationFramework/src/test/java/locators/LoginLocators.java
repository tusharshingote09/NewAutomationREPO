package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginLocators {

    WebDriver driver;

    public LoginLocators(WebDriver driver) {

        this.driver = driver;
    }

    /*
     * Username Textbox
     */

    public WebElement usernameTextbox() {

        return driver.findElement(
                By.name("username"));
    }

    /*
     * Password Textbox
     */

    public WebElement passwordTextbox() {

        return driver.findElement(
                By.name("password"));
    }

    /*
     * Login Button
     */

    public WebElement loginButton() {

        return driver.findElement(
                By.xpath("//button[@type='submit']"));
    }
}























/***package locators;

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
}***/












/***package locators;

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
}***/