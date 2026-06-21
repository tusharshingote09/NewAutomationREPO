//By using the Id locate the element
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class p02_Id_Locator {
	
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/TUSHAR/OneDrive/Desktop/html_Qspider/demo.html");
		Thread.sleep(3000);
		WebElement element = driver.findElement(By.id("fb"));
		element.click();
		String title1 = driver.getTitle();
		Thread.sleep(5000);
		driver.close();
		System.out.println(element);
	}

}
