//Basic program by using getPageSource method to get source code of facebook website.
package A_webDriverMethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class p04_getPageSource_Code {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String SourceCode = driver.getPageSource();
		Thread.sleep(5000);
		driver.close();
		System.out.println(SourceCode);
	}
}
