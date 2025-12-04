import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Data_Provider1 {
	
		@Test(dataProvider = "loginDetails")
		public void login(String username,String password)
		{
			System.out.println(username+"-----"+password);
		}
		
		
		@DataProvider
		public Object[][] loginDetails()
		{
			Object[][] objarr = new Object[3][2];
			
			objarr[0][0]="Dhoni";
			objarr[0][1]="Dhoni7";
			objarr[1][0]="Virat";
		    objarr[1][1]="Virat18";
			objarr[2][0]="Rohit";
			objarr[2][1]="Rohit45";
			return objarr;
		}
	}

