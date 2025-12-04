package listenersUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import baseTest.BaseCalss;

public class ListenersImplementation implements ITestListener,ISuiteListener
{
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;

	@Override
	public void onStart(ISuite suite) 
	{
		Date dt= new Date();
		String newDate = dt.toString().replace(":", "_").replace(" ", "_");
		
		spark=new ExtentSparkReporter("./AdvanceReport/report_"+newDate+".html");
		spark.config().setDocumentTitle("NinzaCRM Test Suite Results");
		spark.config().setReportName("CRM report");
		spark.config().setTheme(Theme.DARK);
		
		Reporter.log("report config",true);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("OS", "Window11");
	}

	@Override
	public void onFinish(ISuite suite)
	{
		report.flush();
		Reporter.log("report backup",true);
	}

	@Override
	public void onTestStart(ITestResult result) 
	{
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO,"==="+result.getMethod().getMethodName()+"STARTED===");
	}

	@Override
	public void onTestSuccess(ITestResult result) 
	{
		
		test.log(Status.PASS,"==="+result.getMethod().getMethodName()+"SUCCESS===");
	}

	@Override
	public void onTestFailure(ITestResult result)
	{
		String testname=result.getMethod().getMethodName();
		Date dt= new Date();
		String newDate = dt.toString().replace(":", "_").replace(" ", "_");
		
		
		TakesScreenshot tks = (TakesScreenshot)BaseCalss.sdriver;
		String temp = tks.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(temp);
		test.log(Status.FAIL,"==="+result.getMethod().getMethodName()+"FAILED===");
	}

	@Override
	public void onTestSkipped(ITestResult result)
	{
		
		test.log(Status.SKIP,"==="+result.getMethod().getMethodName()+"SKIPPED===");
	}
	
}
