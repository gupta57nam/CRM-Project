package base_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import Object_Repository.HomePage;
import Object_Repository.Loginpage;

public class BaseClass {

	public WebDriver driver = null;
	

	@BeforeClass
	public void openBro() throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData.properties");
		Properties Pobj = new Properties();
		Pobj.load(fis);
		String Browser = Pobj.getProperty("Bro");

		if (Browser.equals("Chrome")) {
			driver = new ChromeDriver();
		} else {
			System.setProperty("webdriver.edge.driver", "./resources/msedgedriver.exe");
			driver = new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	}

	@BeforeMethod
	public void LogInToCRM() throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData.properties");
		Properties Pobj = new Properties();
		Pobj.load(fis);
		String URL = Pobj.getProperty("url");
		String User_un = Pobj.getProperty("User_un");
		String User_pwd = Pobj.getProperty("User_pwd");

		driver.get(URL);

		Loginpage lp = new Loginpage(driver);
		lp.getun().sendKeys(User_un);
		lp.getpwd().sendKeys(User_pwd);
		lp.getsignin().click();

	}

	@AfterMethod
	public void LogOutToCRM() throws InterruptedException {
		HomePage hp = new HomePage(driver);

		Thread.sleep(10000);
		hp.getProfile().click();
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20000));
		// wait.until(ExpectedConditions.elementToBeClickable(null))
		hp.getLogout().click();

	}

	@AfterClass
	public void CloseBrowser() {
		driver.quit();

	}

}
