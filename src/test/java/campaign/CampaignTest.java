package campaign;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseTest.BaseCalss;
import genericUtilities.ExcelFileUtility;
import genericUtilities.JavaUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

@Listeners(listenersUtility.ListenersImplementation.class)
public class CampaignTest extends BaseCalss
{
	@Test(groups = "smoke")
	public void toCreateCampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException
	{
		
		ExcelFileUtility eutil = new ExcelFileUtility();
		JavaUtility jutil = new JavaUtility();
		
		String campname = eutil.toReadDataFromExcelFile("Campaign", 1, 2);
		String Target= eutil.toReadDataFromExcelFile("Campaign", 1, 3);
		
		String dateRequired = jutil.togetRequiredDate(30);
		
		
		//Create campaign
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaignBtn().click();
		CampaignPage cp = new CampaignPage(driver);
		cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
		WebElement size = cp.getTargetSize();
		size.clear();
		size.sendKeys(Target);
		WebElement expCloseDate = cp.getDateTf();
        wutil.passInput(driver, expCloseDate, dateRequired);
		cp.getCreateCampaignSubmitBtn().click();
		
		//validation
		WebElement toastmsg = cp.getToastMsg();
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		
		Assert.assertTrue(msg.contains(campname));
		cp.getClosemsg().click();
		
		
	}
	
	@Test(groups="regression")
	public void toCreateCampaignWithMandatoryFileds() throws EncryptedDocumentException, IOException
	{
		ExcelFileUtility eutil = new ExcelFileUtility();
		JavaUtility jutil = new JavaUtility();
		
		String campname = eutil.toReadDataFromExcelFile("Campaign", 1, 2);
		String Target= eutil.toReadDataFromExcelFile("Campaign", 1, 3);

	
		//Create campaign
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaignBtn().click();
		CampaignPage cp = new CampaignPage(driver);
		cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
		WebElement size = cp.getTargetSize();
		size.clear();
		size.sendKeys(Target);
		cp.getCreateCampaignSubmitBtn().click();
		
		//validation
		WebElement toastmsg = cp.getToastMsg();
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		
		Assert.assertTrue(msg.contains(campname));
		/*if(msg.contains(campname))
		{
			System.out.println("Campaign created");
		}
		else {
			System.out.println("campaign not created");
		}*/
		cp.getClosemsg().click();
		
	}
	
	@Test(groups = "smoke")
	public void toCreateCampaignWithStatus() throws EncryptedDocumentException, IOException
	{
		ExcelFileUtility eutil = new ExcelFileUtility();
		JavaUtility jutil = new JavaUtility();
		
		String campname = eutil.toReadDataFromExcelFile("Campaign", 1, 2);
		String Target= eutil.toReadDataFromExcelFile("Campaign", 1, 3);
		
		
		
		//Create campaign
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaignBtn().click();
		CampaignPage cp = new CampaignPage(driver);
		cp.getCampaignNameTF().sendKeys(campname+jutil.randomAlphabets());
		WebElement size = cp.getTargetSize();
		size.clear();
		size.sendKeys(Target);
		cp.getCreateCampaignSubmitBtn().click();
		
		//validation
		WebElement toastmsg = cp.getToastMsg();
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		
		Assert.assertFalse(msg.contains(campname));
		/*if(msg.contains(campname))
		{
			System.out.println("Campaign created");
		}
		else {
			System.out.println("campaign not created");
		}*/
		cp.getClosemsg().click();
		
	}
}
