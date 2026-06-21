// TO get the location i.e x-axis and y-axis of search box of the zomato website 
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p11_getlocation {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/");
		Thread.sleep(3000);
		int x = driver.findElement(By.xpath("//input[@placeholder='Search for restaurant, cuisine or a dish']")).getLocation().getX();
		int y = driver.findElement(By.xpath("//input[@placeholder='Search for restaurant, cuisine or a dish']")).getLocation().getY();
		Thread.sleep(5000);
		driver.close();
		System.out.println("X-axis: " + x);
		System.out.println("Y-axis: " + y);
	}
}