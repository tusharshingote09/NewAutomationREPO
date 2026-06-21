//was using sendkeys methods go to facbook create account page and fill the page.
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p00_ASSIGNMENT_sendkeys_WebElement_id_Locator_createaccount_entering_emailandpassword {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("firstname")).sendKeys("123");
		Thread.sleep(3000);
		driver.findElement(By.name("lastname")).sendKeys("XYZ");
		Thread.sleep(3000);
		driver.findElement(By.id("day")).sendKeys("22");
		Thread.sleep(3000);
		driver.findElement(By.id("month")).sendKeys("Jun");
		Thread.sleep(3000);
		driver.findElement(By.id("year")).sendKeys("2000");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input[value='2']")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("reg_email__")).sendKeys("XYz@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.name("reg_passwd__")).sendKeys("XYz@123");
		Thread.sleep(3000);
		driver.findElement(By.name("websubmit")).click();
		Thread.sleep(5000);
		driver.close();
	}

}
