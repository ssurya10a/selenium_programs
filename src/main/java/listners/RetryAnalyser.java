package listners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyser  implements IRetryAnalyzer{

	@Override
	public boolean retry(ITestResult result) {
		
		int count = 0;
		int max_retries=3;
		if(count < max_retries) {
			count++;
			return true;
		}
		return false;
	}

}
