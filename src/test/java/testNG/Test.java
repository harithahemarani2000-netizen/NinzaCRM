package testNG;

import org.testng.Assert;

public class Test 
{
 @org.testng.annotations.Test(retryAnalyzer = listenersUtility.retryListener.class)
 public void bank()
 {
	System.out.println("Invoice test"); 
	Assert.assertEquals("hdfc", "hfdc");
 }
}
