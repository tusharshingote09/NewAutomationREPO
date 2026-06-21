//Basic program to use getTitle method to get the title of facebook website.
package A_webDriverMethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class p03_getTitle {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String title = driver.getTitle();
		Thread.sleep(5000);
		driver.close();
		System.out.println(title);
	}
}
