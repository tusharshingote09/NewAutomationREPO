package Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(xpath ="(//img[@alt='logo'])[1]")
	private WebElement logo1;
	
	@FindBy(id="loginBtn")
	private WebElement loginBtn;
	
	@FindBy(id="Email")
	private WebElement untbx;
	
	@FindBy(id="Password")
	private WebElement pwtbx;
	

	@FindBy(id="Login")
	private WebElement lgbtn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLogo1() {
		return logo1;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public WebElement getUntbx() {
		return untbx;
	}

	public WebElement getLgbtn() {
		return lgbtn;
	}
	
	public WebElement getPwtbx() {
		return pwtbx;
	}
	
}
