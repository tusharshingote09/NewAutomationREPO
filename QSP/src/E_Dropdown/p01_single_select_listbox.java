package E_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class p01_single_select_listbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		WebElement day = driver.findElement(By.id("day"));
		Thread.sleep(3000);
		Select s1 = new Select(day);
		s1.selectByIndex(13);
		WebElement month = driver.findElement(By.id("month"));
		Thread.sleep(3000);
		Select s2 = new Select(month);
		s2.selectByIndex(1);
		WebElement year = driver.findElement(By.id("year"));
		Thread.sleep(3000);
		Select s3 = new Select(year);
		s3.selectByValue("1999");
		Thread.sleep(3000);
		driver.close();
	}
}
