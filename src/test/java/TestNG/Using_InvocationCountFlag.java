package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Using_InvocationCountFlag {
	@Test (priority = -1, invocationCount = 2)
	public void loginTest() {
		Reporter.log("Login", true);
	}
	
	@Test(invocationCount = 1)
	public void createTest() {
		Reporter.log("create", true);
	}
	

}
