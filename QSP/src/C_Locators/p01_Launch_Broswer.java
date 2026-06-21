// Basic program to launch the browser and close the browser
package C_Locators;
import org.openqa.selenium.chrome.ChromeDriver;

public class p01_Launch_Broswer {
	
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.close();
	}
}
