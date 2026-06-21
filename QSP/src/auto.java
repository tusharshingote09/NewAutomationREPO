import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class auto {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='Search for products, brands and more']")).sendKeys("iphone 16");
		Thread.sleep(3000); 
		List<WebElement> sugg = driver.findElements(By.xpath("//li[@class='desktop-suggestion null']"));
		 Thread.sleep(3000);
		int count = sugg.size();
		 for (int i = 0; i < count; i++) {
			 String auto = sugg.get(i).getText();
			 System.out.println(auto);
		}
		 Thread.sleep(3000);
		 driver.close();
	}
}
