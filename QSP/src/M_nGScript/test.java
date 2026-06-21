package M_nGScript;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import K_Data_Driven_Testing.Methods;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class test {
	WebDriver driver;	
	//For connecting With DataBase
	@BeforeSuite
	public void connectDatabase() {
		Reporter.log("Database Connected",true);
	}
	//For Opening the Browser
	//if use @BeforeTest then we can perform parallel execution
	@BeforeTest
	public void launchedBrowser() {
		 WebDriver value = driver = new ChromeDriver();
		 
		if(value != null) {
		Reporter.log("Browser is Open",true);
		} else{
			Reporter.log("Broswer is not Open",true);
		}
	}
    // for login
	@BeforeMethod
	public void userLogged() {
		Reporter.log("User Logged in sucessfully",true);
	}
	
	
    // for logout
	@AfterMethod
	public void userLogout() {
		Reporter.log("User Logged out sucessfully",true);
	}
	
	//For closing the Browser
	//if use @AfterTest then we can perform parallel execution
	@AfterTest
	public void CloseBrowser() {
		driver.quit();
		Reporter.log("Browser is Close",true);
	}
	
	//For disconnecting With DataBase
	@AfterSuite
	public void disconnectDatabase() {
		Reporter.log("Database Disconnected",true);
	}
}
