package pagepackage;


import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartpage 
{
	WebDriver driver;
		
		@FindBy(id="checkout") WebElement Checkout;
		@FindBy(id="first-name") WebElement fname;
		@FindBy(id="last-name") WebElement lname;
		@FindBy(id="postal-code") WebElement pcode;
		@FindBy(id="continue") WebElement Continue;
		@FindBy(id="finish") WebElement finish;
		
		public cartpage(WebDriver driver) 
		{
			this.driver=driver;
			PageFactory.initElements( driver,this);
		}
			public void checkout()
			{
				Checkout.click();
			}
			public void details(String f_name,String l_name,String p_code)
			{
				fname.sendKeys(f_name);
				lname.sendKeys(l_name);
				pcode.sendKeys(p_code);
				Continue.click();
			}
			
		
				
			
			public void screenshot() throws Exception
			{
				finish.click();
				
				File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				FileHandler.copy(s,new File("C:\\Users\\WIN 11\\OneDrive\\Desktop\\selenium works\\screenshot\\Screenshot.png"));
			}
			
			

			

}

