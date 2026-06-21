package M_nGScript;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.Actitime.genericLibrary.FileLibrary;

public class Baseclass {
	public static WebDriver driver;
	FileLibrary f = new FileLibrary();
	@BeforeSuite
	public void connectToDatabase() {
		Reporter.log("Database connected",true);
	}
	
	@BeforeTest
	public void LaunchBrowser() throws IOException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String URL = f.readDataFromPropertyfile("url");
		driver.get(URL);
		Reporter.log("browser launched sucessfully",true);
	}
	@BeforeMethod
	public void LoginToAcitime() throws IOException {
		String un = f.readDataFromPropertyfile("username");
		driver.findElement(By.id("username")).sendKeys(un);
		String pw = f.readDataFromPropertyfile("password");
		driver.findElement(By.name("pwd")).sendKeys(pw);
		driver.findElement(By.xpath("//div[.='Login '] ")).click();
		Reporter.log("LogoutSuccessful",true);
	}
	
	@AfterMethod
	public void LogoutFromAcitime() throws InterruptedException {
		Thread.sleep(5000);
		driver.findElement(By.id("logoutLink")).click();
		Reporter.log("logout sucessfully", true);
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.quit();
		
	}
	public void disconnectToDatabase() {
		Reporter.log("Database Disconnected",true);
	}
}
