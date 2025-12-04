package TakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import io.opentelemetry.sdk.metrics.data.Data;

public class TakeSceenShotAs {
	
	@Test

	public void scrennshot() throws IOException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		Date dt= new Date();
		String newDate = dt.toString().replace(":", "_").replace(" ", "_");
		TakesScreenshot tks = (TakesScreenshot)driver;
		File temp = tks.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenShots/fbSt_"+newDate+".png");
		FileHandler.copy(temp, dest);
		System.out.println("ScrennShotTaken succesfully");
		driver.quit();
	}

}
