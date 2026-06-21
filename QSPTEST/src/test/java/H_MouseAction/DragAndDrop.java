//WAS to Drag and Drop the content from 
package H_MouseAction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[.='Mouse Actions']")).click();
		driver.findElement(By.xpath("//section[.='Drag & Drop']")).click();
		driver.findElement(By.linkText("Drag Position")).click();
		WebElement src1 = driver.findElement(By.xpath("//div[.='Mobile Charger']"));
		WebElement src2 = driver.findElement(By.xpath("//div[.='Mobile Cover']"));
		WebElement dest1 = driver.findElement(By.xpath("//div[@class='drop-column  min-h-[200px] bg-slate-100']"));
		WebElement src3 = driver.findElement(By.xpath("//div[.='Laptop Charger']"));
		WebElement src4 = driver.findElement(By.xpath("//div[.='Laptop Cover']"));
		WebElement dest2 = driver.findElement(By.xpath("//div[@class='drop-column min-h-[200px] bg-slate-100']"));
		Actions a = new Actions(driver);
		a.dragAndDrop(src1, dest1).perform();
		a.dragAndDrop(src2, dest1).perform();
		a.dragAndDrop(src3, dest2).perform();
		a.dragAndDrop(src4, dest2).perform();
		Thread.sleep(5000);
		driver.quit();
	}

}
