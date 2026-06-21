// soft assert not equals

package M_nGScript;


import static org.testng.Assert.assertEquals;


import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class softAssertnotequals {
	@Test
	public void Verificaton() throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.facebook.com/");
		String expectedresult= "Facebook – log in or sign ";
	    String actualresult = driver.getTitle();
		SoftAssert s = new SoftAssert();
		s.assertNotEquals(actualresult, expectedresult);
		s.assertAll();
		driver.close();
	}
}
