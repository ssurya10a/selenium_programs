package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Using_Priority_Flag {
	@Test
	public void login() {
		Reporter.log("login");
	}
	
	@Test
	public void register() {
		Reporter.log("register");
	}	
	
	@Test
	public void create() {
		Reporter.log("create");
	}
}
