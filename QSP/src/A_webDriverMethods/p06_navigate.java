//Basic program to use navigate method to refresh the page, to go forward and to go back to the back page again.
package A_webDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class p06_navigate {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.navigate().to("file:///C:/Users/TUSHAR/OneDrive/Desktop/html_Qspider/demo.html");
		Thread.sleep(3000);
		driver.findElement(By.id("fb")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);
		driver.findElement(By.id("yt")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().forward();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(5000);
		driver.close();
	}
}
