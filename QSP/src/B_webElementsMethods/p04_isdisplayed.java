// was  by using isDisplayed()to check whether the element or logo is present on the page or not.
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p04_isdisplayed {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Boolean output = driver.findElement(By.xpath("//img[@alt='Facebook']")).isDisplayed();
		Thread.sleep(5000);
		driver.close();
		if(output == true) {
			System.out.println("Logo is Displayed");
		}else {
			System.out.println("Logo is Not Displayed");
		}
		
	}

}
