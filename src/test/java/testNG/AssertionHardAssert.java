package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionHardAssert 
{
	@Test
	public void login()
	{
		String ExpectedTitle="Facebook – log in or sign up";
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String ActTitle=driver.getTitle();
		
		Assert.assertEquals(ExpectedTitle,ActTitle);
		System.out.println("test1");
		System.out.println("test2");
	}
}
