package basepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pagepackage.cartpage;
import pagepackage.homepage;
import pagepackage.swaglogin;

public class baseclass   
{
	public static WebDriver driver;
	public swaglogin obj;
	public homepage homeobj;
	public cartpage cartobj;
	@BeforeTest
	public void setup()
	{
		 ChromeOptions options=new ChromeOptions();
		 options.addArguments("--incognito");
		 
		driver=new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	
	@BeforeMethod
	public void objmethod()
	{
		obj=new swaglogin (driver);
		homeobj=new homepage (driver);
		cartobj=new cartpage(driver);
		
		
	}
	@Test
	public void loginvalidation() throws Exception
	{
		obj=new swaglogin(driver);
		obj.login("standard_user", "secret_sauce");
		Thread.sleep(2000);
	}
	
}

