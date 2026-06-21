package K_Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p03_DataReadFromPropertyFile_usingMethods {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Methods m = new Methods();
		//For URL
		String URL = m.readDataFromProperty("url");
		driver.get(URL);
		//For Username
		String un = m.readDataFromProperty("username");
		driver.findElement(By.id("username")).sendKeys(un);
		//For Password
		String pwd = m.readDataFromProperty("password");
		driver.findElement(By.name("pwd")).sendKeys(pwd);
		driver.findElement(By.xpath("//div[.='Login ']")).click();
		Thread.sleep(10000);
		driver.quit();
	}
}
