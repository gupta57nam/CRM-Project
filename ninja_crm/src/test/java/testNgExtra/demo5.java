package testNgExtra;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo5 {
	@Test(dataProvider="getData")

	public void LoginFb(String username, String password) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		WebElement un = driver.findElement(By.name("email"));
		un.sendKeys(username);
		WebElement pwd = driver.findElement(By.name("pass"));
		pwd.sendKeys(password);
		driver.findElement(By.name("login")).click();
		Thread.sleep(5000);
		driver.quit();

	}

	@DataProvider
	public Object[][] getData() {
		Object[][] credentials = new Object[3][2];
		
		credentials[0][0]="tappu";
		credentials[0][1]="tappusena";
		
		credentials[1][0]="sonu";
		credentials[1][1]="tappusena";
		
		credentials[2][0]="goli";
		credentials[2][1]="tappusena";

		
		return credentials;
	}
}