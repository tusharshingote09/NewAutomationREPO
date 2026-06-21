//WAS to get the window id By using getWindowHandle()
package G_Popups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getWindowHandle {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String winid = driver.getWindowHandle();
		Thread.sleep(5000);
		driver.close();	
		System.out.println(winid);
	}
}
