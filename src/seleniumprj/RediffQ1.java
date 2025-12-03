package seleniumprj;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffQ1 {
	ChromeDriver driver=new ChromeDriver();
	@Before
		public void set()
		{
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");	
		}
	@Test
	public void test()
	{
		WebElement logo= driver.findElement(By.xpath("//*[@id=\"wrapper\"]/table[1]/tbody/tr[1]/td[1]/img"));
		if(logo.isDisplayed())
		{
			System.out.println("displayed");
		}
		else
		{
			System.out.println("not displayed");
		}
		
		
		boolean checkbox=driver.findElement(By.xpath("//*[@id=\"altid_msg\"]/span")).isSelected();
		if(checkbox)
		{
			System.out.println(" selected");
		}
		else
		{
			System.out.println(" not selected");
		}
		WebElement button=driver.findElement(By.xpath("//*[@id=\"tblcrtac\"]/tbody/tr[24]/td[3]/input[1]"));
		boolean r=button.isSelected();
		if(r)
		{
			System.out.println("selected");
		}
		else
		{
			System.out.println("not");
		}
		}
	    
	

}
