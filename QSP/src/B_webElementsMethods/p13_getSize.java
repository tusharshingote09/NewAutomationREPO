//WAS TO get the size i.e height and width of search box of the zomato website 
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p13_getSize {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/");
		Thread.sleep(3000);
		int heigth = driver.findElement(By.xpath("//input[@placeholder='Search for restaurant, cuisine or a dish']")).getSize().getHeight();
		int width = driver.findElement(By.xpath("//input[@placeholder='Search for restaurant, cuisine or a dish']")).getSize().getWidth();
		Thread.sleep(5000);
		driver.close();
		System.out.println("Heigth: " + heigth);
		System.out.println("Width: " + width);
	}
}
