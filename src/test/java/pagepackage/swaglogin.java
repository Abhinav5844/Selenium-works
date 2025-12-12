package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class swaglogin 
{
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"user-name\"]")WebElement username;
	@FindBy(xpath="//*[@id=\"password\"]")WebElement password;
	@FindBy(xpath="//*[@id=\"login-button\"]")WebElement Loginbutton;
	
	public swaglogin(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	public void login(String un,String pass)
	{
		username.sendKeys(un);
		password.sendKeys(pass);
		Loginbutton.click();
	}
	
	public String urlvalidation()
	{
		return(driver.getCurrentUrl());
	}
	
}
