//WAS to use the submit() to submit the form by pressing submit key.
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p15_submit {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Submit Click")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@value='Yes'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//button[@type='submit'])[1]")).submit();
		Thread.sleep(3000);
		driver.close();
	}
}
