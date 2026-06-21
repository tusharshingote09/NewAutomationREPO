// hard assert
// if else 
package M_nGScript;

import static org.testng.Assert.assertEquals;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class hardAssert {
	@Test
	public void Verificaton() throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.facebook.com/");
		String expectedresult= "Facebook – log in or sign up";
		String actualresult = driver.getTitle();
		Assert.assertEquals(actualresult, expectedresult);
//		if (expectedresult.equals(actualresult)){
//			Reporter.log("Title is Matching",true);
//		} else {
//			Reporter.log("Title is Not Matching",true);
//
//		}
		Thread.sleep(5000);
		driver.close();
	}

}
