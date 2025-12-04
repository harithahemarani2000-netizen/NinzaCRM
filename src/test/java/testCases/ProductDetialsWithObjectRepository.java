package testCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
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
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.ProductPage;

public class ProductDetialsWithObjectRepository 
{
	public static void main(String[] args) throws EncryptedDocumentException, IOException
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
		wutil.waitForPagetoLoad(driver);
		driver.get(URL);
		
		LoginPage lp = new LoginPage(driver);
		lp.getUserNameTF().sendKeys(USERNAME);
		lp.getPasswordTF().sendKeys(PASSWORD);
		lp.getSignInTF().click();
	
		
		FileInputStream fis1 = new FileInputStream("./src/test/resources/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Product");
		Row r = sh.getRow(0);
		String ProductName = eutil.toReadDataFromExcelFile("Product", 1, 0);
		String Quantity1 = eutil.toReadDataFromExcelFile("Product", 1, 1);
		String price1 = eutil.toReadDataFromExcelFile("Product", 1, 2);
		
		HomePage hp = new HomePage(driver);
		hp.getProduct().click();
		
		ProductPage pp = new ProductPage(driver);
		pp.getAddProductBtn().click();
		pp.getProductName().sendKeys(ProductName+jutil.randomAlphabets());
		
		WebElement categorydropdown = pp.getProductCategory();
		//DropDown1
		wutil.select(categorydropdown,3);
		WebElement quantity = pp.getQuantity();
		quantity.clear();
		quantity.sendKeys(Quantity1);
		
		WebElement price = pp.getPrice();
		price.clear();
		price.sendKeys(price1);
		
		//Dropdown2
		WebElement vendorDropdown = pp.getVendorId();
		wutil.select(vendorDropdown,1);
		pp.getAddBtn1().click();
		pp.getCloseBtn().click();
		
		//logout
		WebElement icon = hp.getUserIcon();
		wutil.mousehoverOnWebElement(driver, icon);
		WebElement logout = hp.getLogoutBtn();
		wutil.clickOnWebElement(driver,logout);
		driver.quit();

	}
}
