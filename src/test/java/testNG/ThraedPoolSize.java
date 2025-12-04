package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ThraedPoolSize
{
	@Test(invocationCount=4,threadPoolSize=2)
	 public void login() throws InterruptedException
	 {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.facebook.com/");
		 Thread.sleep(2000);
		 driver.quit();
	 }
}
