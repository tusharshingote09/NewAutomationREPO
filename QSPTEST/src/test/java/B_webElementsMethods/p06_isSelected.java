// was  by using isSeleced()to check whether check box is selected(means checked) or not.\
//Not Selected the check box in the Below box
package B_webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p06_isSelected {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/checkbox");
		Thread.sleep(3000);
		boolean select = driver.findElement(By.id("domain1")).isSelected();
		Thread.sleep(5000);
	    driver.close();
	    if(select == true) {
	    	System.out.println("Is Selected");
	    }else {
	    	System.out.println("Is Not Selected");
	    }
		
		
	}

}
