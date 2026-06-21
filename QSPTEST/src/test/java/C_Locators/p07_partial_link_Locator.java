//By using the partialLinkText() locate the element.
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.*;
import org.openqa.selenium.By.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p07_partial_link_Locator {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.partialLinkText("Create")).click();
		Thread.sleep(5000);
		driver.close();
		}
}
