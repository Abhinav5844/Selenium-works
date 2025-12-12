package testpackage;

import org.testng.annotations.Test;

import basepackage.baseclass;

public class cartpagetest extends baseclass
{
	@Test(priority=1)
	public void checkout() 
	{
		homeobj.dropdown(1);
		homeobj.clickaddcart();
		homeobj.carticon();
		cartobj.checkout();
		System.out.println("Checkout pressed");
	}
	
	@Test(priority=2)
	public void info()
	{
		cartobj.details("hawk","marsh","5844");
		System.out.println("Details entered");
	}
	
	@Test(priority=3)
	public void screenshot() throws Exception 
	{
		cartobj.screenshot();
		System.out.println("screenshot taken successfully");
	}

}

