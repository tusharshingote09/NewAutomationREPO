//was to go to the demoappsqspider website and click on the dropdown and by using select class print the first selected option from dropdown and print it on console by using getFirstSelectedOption method
package E_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class p06_multi_getfirstselectedoption_listbox_demoapps {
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
		s.selectByVisibleText("Formal Shoes");
		s.selectByValue("Jeans");
		s.selectByIndex(0);
		s.selectByValue("Casual Pants");
		Thread.sleep(2000);
		//for getfirstSelectedoption
		String text = s.getFirstSelectedOption().getText();
		System.out.println(text);
		Thread.sleep(5000);
		driver.close();
	}

}