// was  by using getAttribute()to get the specific attribute value.
package B_webElementsMethods;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p08_getAttribute {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String text = driver.findElement(By.xpath("//img[@alt='Facebook']")).getAttribute("class");
		Thread.sleep(5000);
		driver.close();
		System.out.println(text);
	}
}
