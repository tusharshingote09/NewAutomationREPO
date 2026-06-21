package I_Scroll;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[.='Popups']")).click();
		driver.findElement(By.xpath("//section[.='Browser Windows']")).click();
		driver.findElement(By.linkText("New Tab")).click();
		driver.findElement(By.xpath("//button[.='Open window in new Tab']")).click();
		Set<String> allwin = driver.getWindowHandles();
		Iterator<String> itr = allwin.iterator();
		String pwin = itr.next();
		String cwin = itr.next();
		driver.switchTo().window(cwin);
		driver.findElement(By.id("email")).sendKeys("abc123@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("abc@123");
		Thread.sleep(2000);
		driver.findElement(By.id("confirm-password")).sendKeys("abc@123");
		Thread.sleep(2000);
		driver.switchTo().window(pwin);
		driver.findElement(By.linkText("Multiple Windows")).click();
		Thread.sleep(5000);
		driver.quit();
		
	}

}
