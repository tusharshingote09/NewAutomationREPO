// was by using Xpath by independent and dependent method  and get the text for iphone from flipkart and print on console
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class p16_Xpath_by_independentanddependent_byFlipkart {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("iphone 16");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		String text = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']/../../../div[2]/div[2]/div[1]/div[1]/div[1]")).getText();
		Thread.sleep(5000);
		driver.close();
		System.out.println(text);
	}

}
