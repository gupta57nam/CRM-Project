package listeners_extra;

import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.Test;

public class List_imp_2 implements IRetryAnalyzer {
	int count = 0;
	int initCount = 5;

	@Override
	public boolean retry(ITestResult result) {
		if (count < initCount) {
			count++;
			return true;
		} else {
			return false;
		}
	}
}

class JustToProve {
	@Test(retryAnalyzer = listeners_extra.List_imp_2.class)
	public void failed() {
		System.out.println("Failed");
		Assert.assertTrue(false);
	}
}