package O_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//Decleration
	@FindBy(id = "email")
	private WebElement untbx;
	
	@FindBy(id = "pass")
	private WebElement pwtbx;
	
	@FindBy(name = "login")
	private WebElement lgbtn;
	
	@FindBy(xpath = "//img[@alt='Facebook']")
	private WebElement log;
	
	@FindBy(xpath = "//h2[.='Facebook helps you connect and share with the people in your life.']")
	private WebElement text;
	
	
	//Initilization
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	//Utilization

	public WebElement getUntbx() {
		return untbx;
	}


	public WebElement getPwtbx() {
		return pwtbx;
	}


	public WebElement getLog() {
		return log;
	}


	public WebElement getText() {
		return text;
	}


	public WebElement getLgbtn() {
		return lgbtn;
	}
	
	
	

}
