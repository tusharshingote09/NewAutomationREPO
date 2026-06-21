//Basic program to use get method to navigate to facebook website the browser
package A_webDriverMethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class p02_get {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(5000);
		driver.close();
	}
}
