//Basic program by using getCurrentUrl method to get url of facebook website.
package A_webDriverMethods;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class p05_getCurrentUrl {
	public static void main(String[] args) throws InterruptedException {
		FirefoxDriver  driver = new FirefoxDriver();
		EdgeDriver driver1 = new EdgeDriver();
		driver.manage().window().maximize();
		driver1.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver1.get("https://www.facebook.com/");
		String url = driver.getCurrentUrl();
		String url1 = driver1.getCurrentUrl();
		Thread.sleep(5000);
		driver.close();
		driver1.close();
		System.out.println(url);
		System.out.println(url1);
		
	}

}
