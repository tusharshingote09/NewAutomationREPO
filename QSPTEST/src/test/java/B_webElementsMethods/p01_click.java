// was  by using click() on the facebook
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p01_click {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/TUSHAR/OneDrive/Desktop/html_Qspider/demo.html");
		driver.findElement(By.name("facebook")).click();
		Thread.sleep(5000);
		driver.close();
		}
}