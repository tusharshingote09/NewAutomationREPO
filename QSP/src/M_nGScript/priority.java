package M_nGScript;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class priority {
	
	@Test (priority = 3)
	public void create() {
		Reporter.log("Hi Good Morning,true",true);
		
		
	}
	
	@Test (priority = 4,enabled = false)
	public void delete() {
		Assert.fail();
		
		Reporter.log("Good Night",true);
		
	}
	
	@Test (priority = 2, invocationCount = 5)
	public void add() {
		Reporter.log("Chaava",true);
	}
	@Test (priority = 1)

	public void update() {
		Reporter.log("Selenium", true);
	}
}