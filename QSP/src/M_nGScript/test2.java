package M_nGScript;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import K_Data_Driven_Testing.Methods;

public class test2 extends test{
	@Test
	public void createCustomer() throws IOException{
		Methods m = new Methods();
		//For URL
		String URL = m.readDataFromProperty("url");
		driver.get(URL);
		//For Username
		String un = m.readDataFromProperty("username");
		driver.findElement(By.id("username")).sendKeys(un);
		//For Password
		String pwd = m.readDataFromProperty("password");
		driver.findElement(By.name("pwd")).sendKeys(pwd);
		driver.findElement(By.xpath("//div[.='Login ']")).click();
		Reporter.log("Customer Created sucessfully",true);
	}
	
	@Test
	public void deleteCustomer() {
		Reporter.log("Customer Created sucessfully",true);
	}

}
