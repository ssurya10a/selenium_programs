package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Using_ThreadPoolSizeFlag {
	public class Using_DependsOnMethodFlag {
		@Test(threadPoolSize = 2, invocationCount = 3)
		public void createTest() {
			Reporter.log("Create" , true);
		}
		
		@Test
		public void loginTest() {
			Reporter.log("Login" , true);
		}
		
		@Test
		public void registerTest() {
			Reporter.log("register" , true);
		}
	}
}
