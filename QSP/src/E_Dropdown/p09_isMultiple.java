//was by using isMultiple() and check whether the dropdown is multi select dropdown or not 
package E_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class p09_isMultiple {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[.='Dropdown']")).click();
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("Multi Select")).click();
		Thread.sleep(3000);
		WebElement output = driver.findElement(By.id("select-multiple-native"));
		Select s = new Select(output);
		boolean out = s.isMultiple();
		Thread.sleep(3000);
		driver.close();
		if (out==true) {
			System.out.println("Its an Multi Select Dropdown");
		}else {
			System.out.println("Its an Multi Select Dropdown");
		}
	}

}
