package annotations;

import org.testng.Reporter;
import org.testng.annotations.Test;

import annotationsBase.BaseClass;

public class AnnotationTest extends BaseClass{
	@Test
	public void test_scenario1() {
		Reporter.log("Test1", true);
	}
	
	@Test
	public void test_scenario2() {
		Reporter.log("Test2", true);
	}
}
