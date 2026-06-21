//By using the linkText() locate the element.
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p06_linktext_Locator {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/TUSHAR/OneDrive/Desktop/html_Qspider/demo.html");
		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(5000);
		driver.close();
	}
}
