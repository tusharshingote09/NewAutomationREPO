// was to handle the calender popup present on the care insurance renew page
package G_Popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class p04_hiddenDivison_calenderpopups {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://www.careinsurance.com/rhicl/proposalcp/renew/index-care");
		driver.findElement(By.id("policynumber")).sendKeys("123");
		driver.findElement(By.id("dob")).click();
		WebElement year = driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		Select s = new Select(year);
		s.selectByVisibleText("2024");
		WebElement month = driver.findElement(By.xpath("//select[@aria-label='Select month']"));
		Select s1 = new Select(month);
		s1.selectByIndex(1);
		driver.findElement(By.linkText("1")).click();
		driver.findElement(By.id("alternative_number")).sendKeys("1234567890");
		Thread.sleep(5000);
		driver.close();
	}
}
