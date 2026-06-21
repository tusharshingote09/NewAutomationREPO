//WAS TO get the tagName of the element by using getTagName(). 
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p14_getTagName {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		String name = driver.findElement(By.xpath("//img[@title='Flipkart']")).getTagName();
		String name1 = driver.findElement(By.name("q")).getTagName();
		Thread.sleep(5000);
		driver.close();
		System.out.println(name);
		System.out.println(name1);
	}
}
