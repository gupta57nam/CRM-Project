package Object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage {
	
	WebDriver driver;
	public CampaignPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="class=\"form-control\"")
	private WebElement search;
	
	@FindBy(linkText="Search by Campaign Id")
	private WebElement searchBYID;
	
	@FindBy(linkText="Search by Campaign Name")
	private WebElement searchByName;
	
	@FindBy(xpath="//span[text()=\"Create Campaign\"]")
	private WebElement createCampaign;
	
	@FindBy(name="expectedCloseDate")
	private WebElement date;
	
	@FindBy(name="campaignName")
	private WebElement campaignName;
	
	@FindBy(name="targetAudience")
	private WebElement targetAudience;
	
	@FindBy(name="campaignStatus")
	private WebElement campaignStatus;
	
	@FindBy(name="description")
	private WebElement description;
	
	@FindBy(name="targetSize")
	private WebElement targetSize;
	
	@FindBy(xpath="//button[text()='Create Campaign']")
	private WebElement create;
	
	
	public WebElement getSearch() {
		return search;
	}
	public WebElement getSearchBYID() {
		return searchBYID;
	}
	public WebElement getSearchByName() {
		return searchByName;
	}
	public WebElement getCreateCampaign() {
		return createCampaign;
	}
	public WebElement getDate() {
		return date;
	}
	public WebElement getCampaignName() {
		return campaignName;
	}
	public WebElement getTargetAudience() {
		return targetAudience;
	}
	public WebElement getCampaignStatus() {
		return campaignStatus;
	}
	public WebElement getDescription() {
		return description;
	}
	public WebElement getTargetSize() {
		return targetSize;
	}
	public WebElement getCreate() {
		return create;
	}

	
	
	
	
	
	
	
	
	
	
	
	

}
