package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pf_fblogin {
	
	WebDriver driver;
	@FindBy (id="email") WebElement fbemail;
	
	@FindBy(id="pass") WebElement fbpaswrd;
	
	@FindBy(name="login") WebElement fblogin;
	
	public pf_fblogin(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setvalues(String email,String paswrd)
	{
		fbemail.sendKeys(email);
		fbpaswrd.sendKeys(paswrd);
	}
	
	public void login()
	{
		fblogin.click();
	}

}
