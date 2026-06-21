// was to print all the auto suggestions present on the flipkart search bar on console.
package D_Find_elements;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class p03_auto_suggestions_link {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("iphone 16");
		Thread.sleep(5000);
		List<WebElement> autosugg = driver.findElements(By.xpath("//li[@class='_3D0G9a']"));
		int count = autosugg.size();
		System.out.println(count);
		for (int i = 0; i < count; i++) {
		String sugg = autosugg.get(i).getText();
		System.out.println(sugg);
		}
		Thread.sleep(5000);
		driver.quit();
	}
}
