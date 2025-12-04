package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class NewTest {
  @Test
  public void TC() {
	  System.out.println("login");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("login");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("logout");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("Launch Browser");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("close Browser");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("Pre Condition");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("Post Condition");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("DB open");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("DB close");
  }
  

}
