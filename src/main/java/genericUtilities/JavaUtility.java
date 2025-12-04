package genericUtilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility 
{
	public int togetRandomNo()
	{
		Random ran = new Random();
		int randomCount = ran.nextInt(500);
		return randomCount;
	}
	
	public String getCurrentDate()
	{
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String currentdate = sim.format(date);
		return currentdate;
	}
	
	public char randomAlphabets() {
		char letter; Random rand = new Random();
		if (rand.nextBoolean()) 
		{ 
		letter = (char) ('a' + rand.nextInt(26)); 
		} 
		else
		{ 
		letter = (char) ('A' + rand.nextInt(26));
		} return letter; 
	} 
	
	public String togetRequiredDate(int days)
	{
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,days);
		String dateRequired = sim.format(cal.getTime());
		return dateRequired;
	}

}
