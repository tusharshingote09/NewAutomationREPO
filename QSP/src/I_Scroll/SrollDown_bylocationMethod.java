package I_Scroll;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SrollDown_bylocationMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bbc.com/");
		JavascriptExecutor j=(JavascriptExecutor) driver;
		Thread.sleep(5000);
		j.executeScript("window.scrollBy(0,2000)");
		int yaxis = driver.findElement(By.xpath("//h2[.='US & Canada news']")).getLocation().getY();
		j.executeScript("window.scrollBy(0,"+yaxis+")");
		Thread.sleep(5000);
		driver.quit();
	}
}
