package Project;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenerImplementation.class)
public class TestScrpts extends base {
	@Test
	public void test(){
		Reporter.log("executed",true);
	}
}
