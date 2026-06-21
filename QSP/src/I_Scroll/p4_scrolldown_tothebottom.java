package I_Scroll;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p4_scrolldown_tothebottom {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bbc.com/");
		JavascriptExecutor j = (JavascriptExecutor) driver;
		Thread.sleep(5000);
		j.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(5000);
		driver.quit();
	}
}
