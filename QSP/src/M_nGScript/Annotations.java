package M_nGScript;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations {
	
	//For connecting With DataBase
	@BeforeSuite
	public void connectDatabase() {
		Reporter.log("Database Connected",true);
	}
	//For Opening the Browser
	//if use @BeforeTest then we can perform parallel execution
	@BeforeTest
	public void launchedBrowser() {
		Reporter.log("Browser is Open",true);
	}
    // for login
	@BeforeMethod
	public void userLogged() {
		Reporter.log("User Logged in sucessfully",true);
	}
	
	@Test
	public void createCustomer() {
		Reporter.log("Customer Created sucessfully",true);
	}
	
	@Test
	public void deleteCustomer() {
		Reporter.log("Customer Created sucessfully",true);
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
		Reporter.log("Browser is Close",true);
	}
	
	//For disconnecting With DataBase
	@AfterSuite
	public void disconnectDatabase() {
		Reporter.log("Database Disconnected",true);
	}
}
