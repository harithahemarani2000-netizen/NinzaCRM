package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled
{

	@Test
	public void add()
	{
		Reporter.log("add",true);
	}
	
	@Test
	public void sub()
	{
		Reporter.log("sub",true);
	}
	
	@Test(enabled=false)
	public void mul()
	{
		Reporter.log("mul",true);
	}
}
