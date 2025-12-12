package testpackage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepackage.swaglogin;

public class swaglogintest extends baseclass
{
//	WebDriver driver;
	@Test(priority=1)
	public void loginvalidation()
	{
		
		obj.login("standard_user","secret_sauce");

	}
	@Test(priority=2)
	public void logincheck()
	{
		String Expected="https://www.saucedemo.com/";       //it's a login page url
		String Actual=obj.urlvalidation();
		
		if(Expected.equals(Actual))
		{
			System.out.println("failed");
		}
		else
		{
			System.out.println("passed");
		}
	}
	

}
