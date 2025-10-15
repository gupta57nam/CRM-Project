package Object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
	this.driver =driver;
	PageFactory.initElements(driver,this);
	}
	@FindBy(linkText="Campaigns")
	 private WebElement Campaigns;
	
	@FindBy(linkText="Contacts")
	 private WebElement Contacts;
	
	@FindBy(linkText="Leads")
	 private WebElement Leads;
	
	@FindBy(linkText="Opportunities")
	private WebElement Opportunities;
	
	@FindBy(linkText="Products")
	 private WebElement products;
	
	@FindBy(linkText= "Quotes")
	private WebElement Quotes;
	
	@FindBy(linkText ="Purchase Order")
	private WebElement PurchaseOrder;
	
	@FindBy(linkText ="Sales Order")
	private WebElement SalesOrder;
	
	@FindBy (linkText= "Invoice")
	 private WebElement Invoice;
	
	@FindBy (linkText="Admin Console")
	 private WebElement AdminConsole;
	
	@FindBy(linkText =" Create User")
	private WebElement CreateUser;
	
	@FindBy(linkText= "View Users")
	private WebElement ViewUsers;
	
	@FindBy(xpath="//div[@class=\"user-icon\"]")
	private WebElement profile;
	
	@FindBy(xpath="//div[@class=\"dropdown-item logout\"]")
	private WebElement logout;
	
	
	public WebElement getCampaigns() {
		return Campaigns;
}
	public WebElement getContacts() {
		return Contacts;
	}
	public WebElement getLeads() {
		return Leads;
	}
	public WebElement getOpportunities() {
		return Opportunities;
	}
	public WebElement getProducts() {
		return products;
	}
	public WebElement getQuotes() {
		return Quotes;
	}
	public WebElement getPurchaseOrder() {
		return PurchaseOrder;
	}
	public WebElement getSalesOrder() {
		return SalesOrder;
	}
	public WebElement getInvoice() {
		return Invoice;
	}
	public WebElement getAdminConsole() {
		return AdminConsole;
		}
	
	public WebElement getCreateUser() {
		return CreateUser;
	}
	public WebElement getViewUsers() {
		return ViewUsers;
	}
	public WebElement getProfile() {
		return profile;
	}
	public WebElement getLogout() {
		return logout;
	}

}
