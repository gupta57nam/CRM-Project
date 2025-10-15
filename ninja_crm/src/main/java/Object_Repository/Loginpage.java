package Object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {

		// Rule 1. No.of web pages= No.of POM Pages
		// Rule 2. No.of web Elements = No. of web element reference/variables
		// Rule 3. Declare them private
		// Rule 4. get them via getters
		// Rule 5. initialize them via initElements()
		
		
		WebDriver driver;
		public Loginpage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);	
		}
		@FindBy(id="username")
		 private WebElement un;
		
		@FindBy(name="password")
		 private WebElement pwd;
		
		@FindBy(tagName="button")
		private WebElement signin;
		
		@FindBy(linkText= "Forgot password?")
		private WebElement forgetPwd;
		
		@FindBy(xpath="//a[text()='Create Account']")
		private WebElement createaccount;
		
		public WebElement getun() {
			return un;
			
		}
		
		public WebElement getpwd() {
			return pwd;
		}
		
		public WebElement getsignin() {
			return signin;
			
		}
		
		public WebElement getforgetPwd() {
			return forgetPwd;
			
		}
		
		public WebElement getcreateaccount() {
			return createaccount;
		}
		
		
		
		
		
		
		
		
		
		
		
	

}
