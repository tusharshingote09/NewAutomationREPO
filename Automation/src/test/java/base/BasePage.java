package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class BasePage {
	
	protected WebDriver driver;
	
	public WebDriver getdrDriver( String browser) {
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}else {
				driver = new EdgeDriver();
			}	
			return driver;
		}
	public void quiteDriver() {
		driver.quit();
	}
}

