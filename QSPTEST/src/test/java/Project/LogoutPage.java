package Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {
	@FindBy(xpath = "(//div[.='T'])[2]")
	private WebElement profile;
	
	@FindBy(xpath = "//li[.='Logout']")
	private WebElement logout;
	
	LogoutPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}

	public WebElement getProfile() {
		return profile;
	}

	public WebElement getLogout() {
		return logout;
	}
	

}
