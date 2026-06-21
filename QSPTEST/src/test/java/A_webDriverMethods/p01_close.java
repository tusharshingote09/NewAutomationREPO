//Basic program  close the browser
package A_webDriverMethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class p01_close {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.close();
	}
}
