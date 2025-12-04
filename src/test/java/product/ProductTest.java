package product;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import baseTest.BaseCalss;
import genericUtilities.ExcelFileUtility;
import genericUtilities.JavaUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.ProductPage;

public class ProductTest extends BaseCalss
{
	@Test(groups = "regression")
	public void toCreateProcductTest() throws EncryptedDocumentException, IOException
	{
	
	ExcelFileUtility eutil = new ExcelFileUtility();
	JavaUtility jutil = new JavaUtility();
	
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
