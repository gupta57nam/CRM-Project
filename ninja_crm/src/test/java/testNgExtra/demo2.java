package testNgExtra;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class demo2 {
	@Test
	public void case2() throws InterruptedException  {
		System.setProperty("webdriver.edge.driver", "./resources/msedgedriver.exe");
		 EdgeDriver driver=new EdgeDriver();
	Thread.sleep(10000);
	driver.close();
	
		
		
	}

	}


