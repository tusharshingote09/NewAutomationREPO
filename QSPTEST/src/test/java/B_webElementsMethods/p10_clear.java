// was  by using clear() clear the text.
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p10_clear {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("email")).sendKeys("xyz123@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.id("email")).clear();
		Thread.sleep(5000);
		driver.close();
	}
}
