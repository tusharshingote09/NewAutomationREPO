// was by using Xpath by independent and dependent method  and get the text for tshirts from amazon and print on console
package C_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class p14_Xpath_by_independentanddependent_byamazon {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("tshirts");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		String text = driver.findElement(By.xpath("//span[text()='Anti Stain Anti Odor Polo T Shirt for Men | Water Repellent | Stretchable T Shirt for Boys | Regular fit |Breathable Cotton | Half Sleeve | Casual Sports Wear for Men']/../../../../../div[2]/div[4]/div[2]/div[1]/a[1]/span[1]")).getText();
		Thread.sleep(5000);
		driver.close();
		System.out.println(text);
	}

}
