package testNgExtra;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class demo3 {
	@Test
	public void case1() {
		System.out.println("case1");
		Reporter.log("case1 Report");
		
	}

	@Test
	public void case2() {
		System.out.println("case2");
		Reporter.log("case2 Report");
		
	}
	@Test
	public void case3() {
		System.out.println("case3");
		Reporter.log("case3 Report");
		
		}
	}


