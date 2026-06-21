//was to go to the demoappsqspider website and click on the dropdown and by using select class and deselect the selected products by using deselect
package E_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class p04_multi_deselect_listbox_demoapps {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Multi Select")).click();
		Thread.sleep(3000);
		WebElement out = driver.findElement(By.id("select-multiple-native"));
		Thread.sleep(3000);
		//for selecting
		Select s = new Select(out);
		s.selectByIndex(0);
		s.selectByValue("Casual Pants");
		s.selectByVisibleText("Formal Shoes");
		s.selectByValue("Jeans");
		Thread.sleep(2000);
		//for deSelecting
		s.deselectByIndex(0);
		s.deselectByValue("Casual Pants");
		s.deselectByVisibleText("Formal Shoes");
		s.deselectByValue("Jeans");
		Thread.sleep(5000);
		driver.close();
	}

}