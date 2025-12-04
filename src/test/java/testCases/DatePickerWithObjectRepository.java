package testCases;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtilities.ExcelFileUtility;
import genericUtilities.JavaUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class DatePickerWithObjectRepository
{
	public static void main(String[] args) throws IOException
	{
		PropertiesFileUtility putil = new PropertiesFileUtility();
		ExcelFileUtility eutil = new ExcelFileUtility();
		JavaUtility jutil = new JavaUtility();
		WebDriverUtility wutil = new WebDriverUtility();
		
		String BROWSER = putil.toReadDataFromPropertiesFile("Browser");
		String URL = putil.toReadDataFromPropertiesFile("Url");
		String USERNAME = putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD = putil.toReadDataFromPropertiesFile("Password");
		
		String campname = eutil.toReadDataFromExcelFile("Campaign", 1, 2);
		String Target= eutil.toReadDataFromExcelFile("Campaign", 1, 3);
		
		WebDriver driver = null;
		if(BROWSER.equals("Chrome"))
		{
			ChromeOptions settings = new ChromeOptions(); 
			Map<String, Object> prefs = new HashMap<>(); 
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs); 
			driver=new ChromeDriver(settings);
		}
		else if(BROWSER.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		else if(BROWSER.equals("Firefox"))
		{
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		
		LoginPage lp = new LoginPage(driver);
		lp.getUserNameTF().sendKeys(USERNAME);
		lp.getPasswordTF().sendKeys(PASSWORD);
		lp.getSignInTF().click();
		
		String dateRequired = jutil.togetRequiredDate(30);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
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
		
		if(msg.contains(campname))
		{
			System.out.println("Campaign created");
		}
		else {
			System.out.println("campaign not created");
		}
		cp.getClosemsg().click();
		
		//logout
		
		WebElement icon = hp.getUserIcon();
		wutil.mousehoverOnWebElement(driver, icon);
		hp.getLogoutBtn().click();
		
		driver.quit();
	}
}
