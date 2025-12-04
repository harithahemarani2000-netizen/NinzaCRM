package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionSoftAssert 
{
	@Test
	public void login()
	{
		String ExpectedTitle="Facebook";                        //ActualTitle="Facebook – log in or sign up"
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		String ActTitle= driver.getTitle();
		
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(ExpectedTitle, ActTitle);
		System.out.println("tets1");
		System.out.println("test2");
		soft.assertAll();
		
		driver.quit();
		
	}
}
