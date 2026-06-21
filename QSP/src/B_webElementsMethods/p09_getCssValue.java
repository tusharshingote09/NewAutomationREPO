// was  by using getCssValue()to get the specific css property.
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p09_getCssValue {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String text = driver.findElement(By.xpath("//img[@alt='Facebook']")).getCssValue("height");
		Thread.sleep(5000);
		driver.close();
		System.out.println(text);
	}
}