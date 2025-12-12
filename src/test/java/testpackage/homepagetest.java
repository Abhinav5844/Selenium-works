package testpackage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepackage.homepage;

public class homepagetest extends baseclass
{
	//extends base class
		//@Test(priority=1)  method for title verification
		//@Test(priority=2)  method for handling dropdown
		//@Test(priority=3)  method for add to cart

	
		@Test(priority=1)
		public void titleverification()
		{
			homepage obj=new homepage(driver);
			String exptitle="https://www.saucedemo.com/";
			String acttitle=obj.titlevalidation();
			
			if(exptitle.equals(acttitle))
			{
				System.out.println("Title match");
				}
			else {
				System.out.println("Title not match");
			}
			}
		@Test(priority=2)
		public void dropdownbutton() throws Exception
		{
			homepage obj=new homepage(driver);
			homeobj.dropdown(1);
			System.out.println("dropdown successfully");
			Thread.sleep(2000);
		}
		@Test(priority=3)
		public void addcart() throws Exception
		{
			homepage obj=new homepage(driver);
			homeobj.clickaddcart();
			System.out.println("click add to product button");
			Thread.sleep(2000);
		}
		@Test(priority=4)
		public void cartbutton()
		{
			homepage obj=new homepage(driver);
			homeobj.carticon();
			System.out.println("click cart icon");
		}

}
	

