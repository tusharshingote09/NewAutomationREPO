// was  by using getText()  get the text present on page
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class p03_getText {
	
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("iphone 16");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		String text = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Ultramarine, 128 GB)']")).getText();
		Thread.sleep(5000);
		driver.close();
		System.out.println(text);
	}
}
