package H_MouseAction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class p01_DoubleClickActions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.linkText("Button")).click();
		driver.findElement(By.linkText("Double Click")).click();
		WebElement element = driver.findElement(By.id("btn20"));
		Actions a = new Actions(driver);
		a.doubleClick(element).perform();
		Thread.sleep(3000);
		driver.close();
	}
}