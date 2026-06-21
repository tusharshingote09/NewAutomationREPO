//was to handle the Authentication Popup by entering username and  password in url
// format     username     password
// https://    admin    :   admin    @.......(rest url)
package G_Popups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p06_authenticationpopup {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://admin:admin@basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/");
		Thread.sleep(5000);
		driver.close();
	}
}
