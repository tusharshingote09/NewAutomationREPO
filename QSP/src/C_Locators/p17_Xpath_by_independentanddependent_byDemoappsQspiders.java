// was by using Xpath by independent and dependent method  and get the text for samsung galaxy from DemoappsQspiders and print on console
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p17_Xpath_by_independentanddependent_byDemoappsQspiders {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/table?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Web Table']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Dynamic Web Table")).click();
		Thread.sleep(3000);
		String price = driver.findElement(By.xpath("//th[text()='Samsung Galaxy']/../td[4]")).getText();
		Thread.sleep(3000);
		driver.close();
		System.out.println(price);
	 }
}	