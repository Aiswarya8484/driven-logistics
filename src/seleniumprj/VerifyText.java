package seleniumprj;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyText {
	ChromeDriver driver=new ChromeDriver();
	@Before
	public void setup()
	{
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void test()
	{
		WebElement Button=driver.findElement(By.id("Register"));
		String actualtext=Button.getAttribute("value");
		System.out.println(actualtext);
		if(actualtext.equals("register"))
		{
			System.out.println("pass");

		}
		else
		{
			System.out.println("fail");

		}
	}

}
