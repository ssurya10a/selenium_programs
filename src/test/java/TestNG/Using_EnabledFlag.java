package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Using_EnabledFlag {
	@Test(enabled = true)
	public void createTest() {
		Reporter.log("Create" , true);
	}
	
	@Test(enabled = false)
	public void loginTest() {
		Reporter.log("Login" , true);
	}

}