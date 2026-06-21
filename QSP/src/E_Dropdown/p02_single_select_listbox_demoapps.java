//was to go to the demoappsqspider website and click on the dropdown and by using select class select the county and state and city.
package E_Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class p02_single_select_listbox_demoapps {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(3000);
		//gender
		WebElement gender = driver.findElement(By.xpath("(//select[@class='border-0 px-3 py-3 placeholder-blueGray-300 text-blueGray-600 bg-white rounded text-sm shadow focus:outline-none focus:ring w-full ease-linear transition-all duration-150'])[1]"));
		Select g = new Select(gender);
		Thread.sleep(2000);
		g.selectByValue("male");
		Thread.sleep(2000);
		//country
		WebElement country = driver.findElement(By.xpath("(//select[@class='border-0 px-3 py-3 placeholder-blueGray-300 text-blueGray-600 bg-white rounded text-sm shadow focus:outline-none focus:ring w-full ease-linear transition-all duration-150'])[2]"));
		Select c = new Select(country);
		Thread.sleep(2000);
		c.selectByValue("India");
		Thread.sleep(2000);
		//state
		WebElement state = driver.findElement(By.xpath("(//select[@class='border-0 px-3 py-3 placeholder-blueGray-300 text-blueGray-600 bg-white rounded text-sm shadow focus:outline-none focus:ring w-full ease-linear transition-all duration-150'])[3]"));
	    Select s = new Select(state);
	    Thread.sleep(2000);
	    s.selectByValue("Maharashtra");
	    Thread.sleep(2000);
	    //city
	    WebElement city = driver.findElement(By.xpath("(//select[@class='border-0 px-3 py-3 placeholder-blueGray-300 text-blueGray-600 bg-white rounded text-sm shadow focus:outline-none focus:ring w-full ease-linear transition-all duration-150'])[4]"));
	  	Select t = new Select(city);
	    Thread.sleep(2000);
	    t.selectByValue("Thane");
	    Thread.sleep(2000);
	    driver.close();
	}

}
