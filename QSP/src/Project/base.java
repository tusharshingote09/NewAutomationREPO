package Project;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import graphql.org.antlr.v4.runtime.tree.xpath.XPath;

public class base {
	public WebDriver driver;
	Methods m = new Methods();
	@BeforeSuite
	public void ConnectDatabase() {
		Reporter.log("DataBase Connected Sucessfully",true);
	}
	
	@BeforeTest
	public void LaunchBrowser() throws IOException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String URL = m.readPropertyFile("url");
		driver.get(URL);
		Reporter.log("Browser Lanuched Sucessfully",true);
	}
	
	@BeforeMethod
	public void LoginShoppersstack() throws IOException, InterruptedException{
		Thread.sleep(20000);
		LoginPage lp = new LoginPage(driver);
		WebElement login = lp.getLoginBtn();
		login.click();
		String un = m.readPropertyFile("username");
		WebElement username = lp.getUntbx();
		username.sendKeys(un);
		String pw = m.readPropertyFile("password");
		WebElement password = lp.getPwtbx();
		password.sendKeys(pw);
		WebElement logged = lp.getLgbtn();
		logged.click();
		Thread.sleep(5000);
		Reporter.log("Logged In Sucessfully",true);
		
	}
	@AfterMethod
	public void LogoutShoppersstack() {
		LogoutPage lp = new LogoutPage(driver);
		WebElement pro = lp.getProfile();
		pro.click();
		WebElement logout = lp.getLogout();
		logout.click();
		Reporter.log("Logout Sucessfully",true);
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.quit();
		Reporter.log("Browser Closed Sucessfully",true);
	}
	
	@AfterSuite
	public void disconnectDatabase() {
		Reporter.log("DataBase Disconnected Sucessfully",true);
		
	}
	

}
