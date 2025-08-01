package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
	@Test
	public void demotest1()
	{
		//System.out.println("surya");
		Reporter.log("surya", true);
	}
	@Test
	public void demotest2()
	{
		//System.out.println("sandeep");
		Reporter.log("sandeep", true);
	}
}
