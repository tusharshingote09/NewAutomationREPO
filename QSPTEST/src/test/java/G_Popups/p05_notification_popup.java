// was to handle the notification popup present on the yatra page by using the chromeOptions class by creating object.
package G_Popups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class p05_notification_popup {
	public static void main(String[] args) throws InterruptedException {
	ChromeOptions option = new ChromeOptions();
	option.addArguments("--disable-notifications");
	WebDriver driver = new ChromeDriver(option);
	driver.manage().window().maximize();
	driver.get("https://www.yatra.com/");
	Thread.sleep(5000);
	driver.close();
	}
}
