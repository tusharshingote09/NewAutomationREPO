// WAS by using ref_vairable.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)) to wait 
package F_Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class p02_explicitWait {
	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait1.until(ExpectedConditions.titleContains("Text"));
		driver.findElement(By.xpath("//section[.='Dropdown']")).click();
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait2.until(ExpectedConditions.titleContains("Dropdown"));
		driver.findElement(By.partialLinkText("Multi Select")).click();
		WebElement output = driver.findElement(By.id("select-multiple-native"));
		Select s = new Select(output);
		String option = s.getWrappedElement().getText();
		System.out.println(option);
		driver.close();
	}
}
