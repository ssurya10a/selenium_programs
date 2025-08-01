package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Using_DependsOnMethodFlag {
	@Test(dependsOnMethods = "loginTest")
	public void createTest() {
		Reporter.log("Create" , true);
	}
	
	@Test(dependsOnMethods = "registerTest")
	public void loginTest() {
		Reporter.log("Login" , true);
	}
	
	@Test
	public void registerTest() {
		Reporter.log("register" , true);
	}
}
