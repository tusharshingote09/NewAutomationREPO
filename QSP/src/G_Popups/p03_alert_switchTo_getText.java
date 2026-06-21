// to handle the popups use the switchTo() and get Text
package G_Popups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p03_alert_switchTo_getText {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[.='Popups']")).click();
		driver.findElement(By.xpath("//section[.='Javascript']")).click();
		driver.findElement(By.linkText("Confirm")).click();
		driver.findElement(By.xpath("//button[.='Confirm Box']")).click();
		Thread.sleep(3000);
		Alert a = driver.switchTo().alert();
		String text = a.getText();
		a.dismiss();
		Thread.sleep(5000);
		driver.close();
		System.out.println(text);
	}
}
