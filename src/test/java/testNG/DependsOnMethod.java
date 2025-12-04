package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethod 
{
	@Test
	public void createAcc()
	{
		Reporter.log("Created",true);
	}
	@Test(dependsOnMethods = "createAcc")
	public void editAcc()
	{
		Reporter.log("Edited",true);
	}
	@Test(dependsOnMethods = {"createAcc","editAcc"})
	public void deleteAcc()
	{
		Reporter.log("Deleted",true);
	}
}
