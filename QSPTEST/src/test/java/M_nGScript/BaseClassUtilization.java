package M_nGScript;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import N_ScreenShot.ListenerImplementation;

@Listeners(ListenerImplementation.class)
public class BaseClassUtilization extends Baseclass {
	@Test
	public void clickOnTask() throws InterruptedException{
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[.='Tasks'")).click();
		Reporter.log("clicked on task",true);
	}
	@Test
	public void clickReports() throws InterruptedException{
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[.='Reports'")).click();
		Reporter.log("clicked on report",true);
	}
}
