// was by using Xpath by indexing use attribute method for indexing and get the text for tshirts and print on console
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class p13_Xpath_by_indexing_using_attributefunction {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		driver.findElement(By.xpath("//input[@placeholder='Search for products, brands and more']")).sendKeys("tshirts");
		driver.findElement(By.xpath("//span[@class='myntraweb-sprite desktop-iconSearch sprites-search']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//label[@class='common-customRadio gender-label'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//label[@class='vertical-filters-label common-customCheckbox'])[6]")).click();
		Thread.sleep(2000);
		String text = driver.findElement(By.xpath("(//h3[@class='product-brand'])[6]")).getText();
		Thread.sleep(5000);
		driver.close();
		System.out.println(text);
	}
}
