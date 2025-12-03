package seleniumprj;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contains {
	 ChromeDriver driver=new  ChromeDriver();
  @Before
	public void setup()
	{
		    driver.get("https://www.facebook.com");	
	}
  @Test
  public void test()
  {
	    driver.findElement(By.xpath("//*[contains(@id,'u_0_5')]")).click();
  
  }

}
