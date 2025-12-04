package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage 
{
	WebDriver driver;
	public CampaignPage(WebDriver driver)
	{
		this.driver=driver;
	    PageFactory.initElements(driver,this);	
	}
	
	@FindBy(name="campaignName")
	private WebElement campaignNameTF;
	
	@FindBy(name="campaignStatus")
	private WebElement campaignStatusTF;
	
	@FindBy(name="targetSize")
	private WebElement TargetSize;
	
	@FindBy(name="expectedCloseDate")
	private WebElement dateTf;
	
	@FindBy(xpath="//button[text()='Create Campaign']")
	private WebElement CreateCampaignSubmitBtn;
	
	@FindBy(xpath="//div[@role='alert']")
	private WebElement toastMsg;
	
	@FindBy(xpath="//button[@aria-label='close']")
	private WebElement closemsg;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCampaignNameTF() {
		return campaignNameTF;
	}

	public WebElement getCampaignStatusTF() {
		return campaignStatusTF;
	}

	public WebElement getTargetSize() {
		return TargetSize;
	}

	public WebElement getDateTf() {
		return dateTf;
	}

	public WebElement getCreateCampaignSubmitBtn() {
		return CreateCampaignSubmitBtn;
	}

	public WebElement getToastMsg() {
		return toastMsg;
	}

	public WebElement getClosemsg() {
		return closemsg;
	}
	
	
}
