//Basic program of manage method to maximize/minimize method
package A_webDriverMethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class p07_manage {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.close();
	}
}


