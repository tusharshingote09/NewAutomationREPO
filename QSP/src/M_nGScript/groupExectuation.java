package M_nGScript;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class groupExectuation {
	@Test(groups = "smoke")
	public void create() {
		Reporter.log("rules for testing",true);
	}
	
	@Test(groups = "regression")
	public void delete() {
		Reporter.log("deleted",true);
	}
	
	@Test(groups = "fuctionality")
	public void update() {
		Reporter.log("updated",true);
	}
	
	@Test(groups = {"smoke","regression"})
	public void add() {
		Reporter.log("added",true);
	}
 
}
