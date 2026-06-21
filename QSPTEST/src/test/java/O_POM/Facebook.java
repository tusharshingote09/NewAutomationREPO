package O_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Facebook {
	@Test
	public void test() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		LoginPage lp = new LoginPage(driver);
		WebElement un = lp.getUntbx();
		driver.navigate().refresh();
		un.sendKeys("abc@gmail.com");
		WebElement pwd = lp.getPwtbx();
		pwd.sendKeys("abc@123456");
		boolean logs = lp.getLog().isDisplayed();
		SoftAssert s = new SoftAssert();
		s.equals(logs);
		s.assertAll();
		Reporter.log("Image is Displayed",true);
		boolean texts = lp.getText().isDisplayed();
		s.equals(texts);
		s.assertAll();
		Reporter.log("Text is Displayed",true);
		Thread.sleep(5000);
		driver.quit();
	}

}
