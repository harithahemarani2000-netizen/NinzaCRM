package baseTest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class BaseCalss
{
	public PropertiesFileUtility putil = new PropertiesFileUtility();
	public WebDriverUtility wutil = new WebDriverUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver=null;   //listener
	
	@BeforeSuite(groups = {"smoke","regression"})
	public void beforeSuite()
	{
		Reporter.log("DB connectivity open",true);
		
	}
	
	//@Parameters("BROWSER")
	@BeforeClass(groups = {"smoke","regression"})
	public void beforeClass() throws IOException                       //beforeClass(String BROWSER)
	{
		//String BROWSER = putil.toReadDataFromPropertiesFile("Browser");
		String BROWSER = System.getProperty("Browser");    //command line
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
		sdriver=driver;
		Reporter.log("Lanched Browser",true);
	}
	
	@BeforeMethod(groups = {"smoke","regression"})
	public void beforeMethod() throws IOException
	{
		String URL = putil.toReadDataFromPropertiesFile("Url");
		String USERNAME = putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD = putil.toReadDataFromPropertiesFile("Password");
		driver.manage().window().maximize();
		wutil.waitForPagetoLoad(driver);
		driver.get(URL);
		
		LoginPage lp = new LoginPage(driver);
		lp.getUserNameTF().sendKeys(USERNAME);
		lp.getPasswordTF().sendKeys(PASSWORD);
		lp.getSignInTF().click();
		Reporter.log("login",true);
	}
	
	@AfterMethod(groups = {"smoke","regression"})
	public void afterMethod()
	{
		HomePage hp = new HomePage(driver);
		WebElement icon = hp.getUserIcon();
		wutil.mousehoverOnWebElement(driver, icon);
		hp.getLogoutBtn().click();
		Reporter.log("logout",true);
	}
	
	@AfterClass(groups = {"smoke","regression"})
	public void afterClass()
	{
		Reporter.log("closed browser",true);
		driver.quit();
	}
	
	@AfterSuite(groups = {"smoke","regression"})
	public void afterSuite()
	{
		Reporter.log("DB connectivity close",true);
	}
}
