// WAS by using getWrappedElement() to get all options from the dropdown, if use this we no need to use loops and by using this we will get the address of the all options so we use getText() also
package E_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class p10_isWrappedElement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[.='Dropdown']")).click();
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("Multi Select")).click();
		Thread.sleep(3000);
		WebElement output = driver.findElement(By.id("select-multiple-native"));
		Select s = new Select(output);
		String option = s.getWrappedElement().getText();
		System.out.println(option);
		Thread.sleep(3000);
		driver.close();
	}
}
