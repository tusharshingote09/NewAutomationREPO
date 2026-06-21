//By using the cssSelector() search product on flipkart and locate the element.
package C_Locators;

import java.awt.Button;

import org.bouncycastle.asn1.cmc.TaggedAttribute;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class P08_cssSelector_locator {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.findElement(By.name("q")).sendKeys("Shoes");
		driver.findElement(By.cssSelector("Button[type='submit']")).click();
		Thread.sleep(3000);
		driver.close();
	}
}
