package listners;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import annotationsBase.BaseClass;

@Listeners(TestNG.Listerners.class)
public class ListernersTest extends BaseClass{
	@Test
	public void demoTest() {
		Reporter.log("Test Execution");
		Assert.fail();
	}

}
