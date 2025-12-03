package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FBloginPage {
	WebDriver driver;
	By fbemail=By.id("email");
	By fbpaswrd=By.id("pass");
	By fblogin=By.name("login");
	
	public FBloginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void setvalues(String email,String paswrd)
	{
		driver.findElement(fbemail).sendKeys(email);
		driver.findElement(fbpaswrd).sendKeys(paswrd);
	}
	
	public void login()
	{
		driver.findElement(fblogin).click();
	}
	

}
