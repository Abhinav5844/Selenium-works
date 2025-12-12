package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class homepage 
{
	// title verification 
    // handle dropdown (using pagefactory to locate)
   // add to cart
	// cart icon click
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")WebElement dropdown;
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-bike-light\"]")WebElement addcart;
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")WebElement carticon;
	

	public homepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);

	}
	public String titlevalidation() 
	{
		return(driver.getTitle());
	}
	public void dropdown(int index)
	{
		dropdown.click();
		Select se = new Select(dropdown);
		 se.selectByVisibleText("Price (low to high)");
	}
	
	public void clickaddcart()
	{
		addcart.click();
	}
	public void carticon()
	{
		carticon.click();
	}
}
























 
