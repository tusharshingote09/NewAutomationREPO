//was by using Xpath by attribute and click on the search button by searching kissik song on youtube and play the song.
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class p10_Xpath_by_Attribute_for_youtube {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		driver.findElement(By.name("search_query")).sendKeys("kissik");
		driver.findElement(By.xpath("//button[@aria-label='Search']")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//a[@title='KISSIK Lyrical Video | Pushpa 2 The Rule | Allu Arjun | Sukumar | Sreeleela | DSP']")).click();
		Thread.sleep(10000);
		driver.close();
	}
}

