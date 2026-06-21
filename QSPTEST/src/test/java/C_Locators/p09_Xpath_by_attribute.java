//was by using Xpath by attribute and click on the search button.
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class p09_Xpath_by_attribute {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("asics");
		driver.findElement(By.xpath("//button[@title='Search for Products, Brands and More']")).click();
		Thread.sleep(5000);
		driver.close();
	}
}
