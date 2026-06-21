// was  by using isEnabled()to check whether login  button is clickable or not  without filling the Details.
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p05_isEnable {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		//driver.get("https://www.facebook.com/");
		//boolean output = driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).isEnabled();
        boolean output = driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
        Thread.sleep(5000);
        driver.close();
        if(output == true) {
        	System.out.println("Login button is enable");
        }else {
        	System.out.println("Login button is disable");
        }
        }
}
