//WAS to get the window id By using getWindowHandles() and use for each loop to print it one by one on the console. 
// and use close method in for each loop to close the all windows one by one and to switch the control use switchTo() without using quite.
// if we dont use close() in the loop then only parent window will be closed and child will be there only
package G_Popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getWindowHandles {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//section[.='Popups']")).click();
		driver.findElement(By.xpath("//section[.='Browser Windows']")).click();
		driver.findElement(By.linkText("Multiple Windows")).click();
		driver.findElement(By.xpath("//button[.='Click to open multiple popup windows']")).click();
		String pwin = driver.getWindowHandle();
		Set<String> allwinid = driver.getWindowHandles();
		for (String win : allwinid) {
			driver.switchTo().window(win);
			if (!pwin.equals(allwinid)) {
				Thread.sleep(2000);
				driver.close();
				System.out.println(win);
			}
		}
		Thread.sleep(5000);
	}
}
